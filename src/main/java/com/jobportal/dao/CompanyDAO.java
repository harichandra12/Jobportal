package com.jobportal.dao;

import com.jobportal.model.Company;
import com.jobportal.util.DBConnection;
import java.sql.*;

public class CompanyDAO {

    public Company findByRecruiter(int recruiterId) throws SQLException {
        String sql = "SELECT * FROM companies WHERE recruiter_id = ? ORDER BY id LIMIT 1";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, recruiterId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Company co = new Company();
                co.setId(rs.getInt("id"));
                co.setRecruiterId(rs.getInt("recruiter_id"));
                co.setName(rs.getString("name"));
                co.setLocation(rs.getString("location"));
                return co;
            }
        }
    }

    // Returns the recruiter's company; creates it on the first job post.
    public Company getOrCreate(int recruiterId, String name, String location) throws SQLException {
        Company existing = findByRecruiter(recruiterId);
        if (existing != null) return existing;

        String sql = "INSERT INTO companies(recruiter_id, name, location) VALUES(?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, recruiterId);
            ps.setString(2, name);
            ps.setString(3, location);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                Company co = new Company();
                co.setRecruiterId(recruiterId);
                co.setName(name);
                co.setLocation(location);
                if (keys.next()) co.setId(keys.getInt(1));
                return co;
            }
        }
    }
}
