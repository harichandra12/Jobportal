package com.jobportal.dao;

import com.jobportal.model.Application;
import com.jobportal.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ApplicationDAO {

    private Application mapBasic(ResultSet rs) throws SQLException {
        Application a = new Application();
        a.setId(rs.getInt("id"));
        a.setJobId(rs.getInt("job_id"));
        a.setCandidateId(rs.getInt("candidate_id"));
        a.setStatus(rs.getString("status"));
        a.setAppliedOn(rs.getTimestamp("applied_on"));
        a.setJobTitle(rs.getString("job_title"));
        a.setCompany(rs.getString("company"));
        return a;
    }

    // Candidate applies (returns false if already applied)
    public boolean apply(int jobId, int candidateId) throws SQLException {
        String sql = "INSERT INTO applications(job_id, candidate_id) VALUES(?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, candidateId);
            return ps.executeUpdate() == 1;
        } catch (SQLIntegrityConstraintViolationException dup) {
            return false; // unique key (job_id, candidate_id)
        }
    }

    // Candidate withdraws their own application
    public boolean withdraw(int appId, int candidateId) throws SQLException {
        String sql = "DELETE FROM applications WHERE id = ? AND candidate_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, appId);
            ps.setInt(2, candidateId);
            return ps.executeUpdate() == 1;
        }
    }

    public List<Application> listByCandidate(int candidateId) throws SQLException {
        String sql = "SELECT a.*, j.title AS job_title, c.name AS company "
                   + "FROM applications a "
                   + "JOIN jobs j ON j.id = a.job_id "
                   + "JOIN companies c ON c.id = j.company_id "
                   + "WHERE a.candidate_id = ? ORDER BY a.applied_on DESC";
        List<Application> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, candidateId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapBasic(rs));
            }
        }
        return list;
    }

    // Ids of jobs the candidate already applied to (to show "Applied" instead of a button)
    public Set<Integer> appliedJobIds(int candidateId) throws SQLException {
        Set<Integer> ids = new HashSet<>();
        String sql = "SELECT job_id FROM applications WHERE candidate_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, candidateId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ids.add(rs.getInt(1));
            }
        }
        return ids;
    }

    // Applicants of one job, only if the job belongs to this recruiter
    public List<Application> listByJob(int jobId, int recruiterId) throws SQLException {
        String sql = "SELECT a.*, j.title AS job_title, c.name AS company, "
                   + "u.name AS candidate_name, u.email AS candidate_email, "
                   + "p.skills AS p_skills, p.experience AS p_experience, p.resume_path AS p_resume "
                   + "FROM applications a "
                   + "JOIN jobs j ON j.id = a.job_id "
                   + "JOIN companies c ON c.id = j.company_id "
                   + "JOIN users u ON u.id = a.candidate_id "
                   + "LEFT JOIN candidate_profiles p ON p.user_id = a.candidate_id "
                   + "WHERE a.job_id = ? AND c.recruiter_id = ? ORDER BY a.applied_on DESC";
        List<Application> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, jobId);
            ps.setInt(2, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Application a = mapBasic(rs);
                    a.setCandidateName(rs.getString("candidate_name"));
                    a.setCandidateEmail(rs.getString("candidate_email"));
                    a.setSkills(rs.getString("p_skills"));
                    a.setExperience(rs.getString("p_experience"));
                    a.setResumePath(rs.getString("p_resume"));
                    list.add(a);
                }
            }
        }
        return list;
    }

    // Recruiter can update only applications of THEIR OWN jobs
    public boolean updateStatus(int appId, String status, int recruiterId) throws SQLException {
        String sql = "UPDATE applications a "
                   + "JOIN jobs j ON j.id = a.job_id "
                   + "JOIN companies c ON c.id = j.company_id "
                   + "SET a.status = ? WHERE a.id = ? AND c.recruiter_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, appId);
            ps.setInt(3, recruiterId);
            return ps.executeUpdate() == 1;
        }
    }

    public int countShortlistedForRecruiter(int recruiterId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM applications a "
                   + "JOIN jobs j ON j.id = a.job_id "
                   + "JOIN companies c ON c.id = j.company_id "
                   + "WHERE c.recruiter_id = ? AND a.status = 'SHORTLISTED'";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public int count() throws SQLException {
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM applications")) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    // True if this candidate applied to at least one job of this recruiter
    // (used to decide whether the recruiter may open the candidate's resume)
    public boolean recruiterCanView(int recruiterId, int candidateId) throws SQLException {
        String sql = "SELECT 1 FROM applications a "
                   + "JOIN jobs j ON j.id = a.job_id "
                   + "JOIN companies c ON c.id = j.company_id "
                   + "WHERE a.candidate_id = ? AND c.recruiter_id = ? LIMIT 1";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, candidateId);
            ps.setInt(2, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
