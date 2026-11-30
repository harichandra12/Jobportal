package com.jobportal.dao;

import com.jobportal.model.CandidateProfile;
import com.jobportal.util.DBConnection;
import java.sql.*;

public class CandidateDAO {

    // Always returns an object (empty fields if the candidate has no profile yet).
    public CandidateProfile getProfile(int userId) throws SQLException {
        String sql = "SELECT * FROM candidate_profiles WHERE user_id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                CandidateProfile p = new CandidateProfile();
                p.setUserId(userId);
                if (rs.next()) {
                    p.setSkills(rs.getString("skills"));
                    p.setExperience(rs.getString("experience"));
                    p.setResumePath(rs.getString("resume_path"));
                }
                return p;
            }
        }
    }

    public void saveProfile(int userId, String skills, String experience) throws SQLException {
        String sql = "INSERT INTO candidate_profiles(user_id, skills, experience) VALUES(?,?,?) "
                   + "ON DUPLICATE KEY UPDATE skills = ?, experience = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, skills);
            ps.setString(3, experience);
            ps.setString(4, skills);
            ps.setString(5, experience);
            ps.executeUpdate();
        }
    }

    // Stores the (random) file name of the uploaded resume
    public void saveResume(int userId, String fileName) throws SQLException {
        String sql = "INSERT INTO candidate_profiles(user_id, resume_path) VALUES(?,?) "
                   + "ON DUPLICATE KEY UPDATE resume_path = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, fileName);
            ps.setString(3, fileName);
            ps.executeUpdate();
        }
    }
}
