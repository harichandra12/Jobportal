package com.jobportal.model;

public class CandidateProfile {
    private int userId;
    private String skills;
    private String experience;
    private String resumePath;

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }
    public String getResumePath() { return resumePath; }
    public void setResumePath(String resumePath) { this.resumePath = resumePath; }
}
