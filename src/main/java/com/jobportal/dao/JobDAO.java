package com.jobportal.dao;

import com.jobportal.model.Job;
import com.jobportal.util.DBConnection;
import com.jobportal.util.Params;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    private static final String BASE =
        "SELECT j.*, c.name AS company, "
      + "(SELECT COUNT(*) FROM applications a WHERE a.job_id = j.id) AS applicant_count "
      + "FROM jobs j JOIN companies c ON c.id = j.company_id ";

    private Job map(ResultSet rs) throws SQLException {
        Job j = new Job();
        j.setId(rs.getInt("id"));
        j.setCompanyId(rs.getInt("company_id"));
        j.setTitle(rs.getString("title"));
        j.setDescription(rs.getString("description"));
        j.setSkills(rs.getString("skills"));
        j.setLocation(rs.getString("location"));
        j.setSalary(rs.getString("salary"));
        j.setJobType(rs.getString("job_type"));
        j.setPostedOn(rs.getTimestamp("posted_on"));
        j.setCompany(rs.getString("company"));
        j.setApplicantCount(rs.getInt("applicant_count"));
        return j;
    }

    private List<Job> query(String tail, Object... params) throws SQLException {
        List<Job> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(BASE + tail)) {
            for (int i = 0; i < params.length; i++) ps.setObject(i + 1, params[i]);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    // Search by title/skill and location (any logged-in user)
    public List<Job> search(String keyword, String location) throws SQLException {
        String k = "%" + Params.clean(keyword) + "%";
        String l = "%" + Params.clean(location) + "%";
        return query("WHERE (j.title LIKE ? OR COALESCE(j.skills,'') LIKE ?) "
                   + "AND COALESCE(j.location,'') LIKE ? ORDER BY j.posted_on DESC", k, k, l);
    }

    public Job findById(int id) throws SQLException {
        List<Job> l = query("WHERE j.id = ?", id);
        return l.isEmpty() ? null : l.get(0);
    }

    // Only returns the job if it belongs to this recruiter
    public Job findOwned(int id, int recruiterId) throws SQLException {
        List<Job> l = query("WHERE j.id = ? AND c.recruiter_id = ?", id, recruiterId);
        return l.isEmpty() ? null : l.get(0);
    }

    public List<Job> listByRecruiter(int recruiterId) throws SQLException {
        return query("WHERE c.recruiter_id = ? ORDER BY j.posted_on DESC", recruiterId);
    }

    public List<Job> listAll() throws SQLException {
        return query("ORDER BY j.posted_on DESC");
    }

    public boolean insert(Job j) throws SQLException {
        String sql = "INSERT INTO jobs(company_id,title,description,skills,location,salary,job_type) "
                   + "VALUES(?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, j.getCompanyId());
            ps.setString(2, j.getTitle());
            ps.setString(3, j.getDescription());
            ps.setString(4, j.getSkills());
            ps.setString(5, j.getLocation());
            ps.setString(6, j.getSalary());
            ps.setString(7, j.getJobType());
            return ps.executeUpdate() == 1;
        }
    }

    // Recruiter can edit only their own jobs
    public boolean update(Job j, int recruiterId) throws SQLException {
        String sql = "UPDATE jobs j JOIN companies c ON c.id = j.company_id "
                   + "SET j.title = ?, j.description = ?, j.skills = ?, j.location = ?, "
                   + "j.salary = ?, j.job_type = ? "
                   + "WHERE j.id = ? AND c.recruiter_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, j.getTitle());
            ps.setString(2, j.getDescription());
            ps.setString(3, j.getSkills());
            ps.setString(4, j.getLocation());
            ps.setString(5, j.getSalary());
            ps.setString(6, j.getJobType());
            ps.setInt(7, j.getId());
            ps.setInt(8, recruiterId);
            return ps.executeUpdate() == 1;
        }
    }

    // Recruiter can delete only their own jobs
    public boolean delete(int jobId, int recruiterId) throws SQLException {
        String sql = "DELETE j FROM jobs j JOIN companies c ON c.id = j.company_id "
                   + "WHERE j.id = ? AND c.recruiter_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, recruiterId);
            return ps.executeUpdate() == 1;
        }
    }

    // Admin: delete any job
    public boolean deleteAny(int jobId) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM jobs WHERE id = ?")) {
            ps.setInt(1, jobId);
            return ps.executeUpdate() == 1;
        }
    }

    public int count() throws SQLException {
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM jobs")) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }
}
