package com.jobportal.model;

import java.sql.Timestamp;

public class Job {
    private int id;
    private int companyId;
    private String title;
    private String description;
    private String skills;
    private String location;
    private String salary;
    private String jobType;
    private String company;
    private int applicantCount;
    private Timestamp postedOn;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCompanyId() { return companyId; }
    public void setCompanyId(int companyId) { this.companyId = companyId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }
    public String getJobType() { return jobType; }
    public void setJobType(String jobType) { this.jobType = jobType; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public int getApplicantCount() { return applicantCount; }
    public void setApplicantCount(int applicantCount) { this.applicantCount = applicantCount; }
    public Timestamp getPostedOn() { return postedOn; }
    public void setPostedOn(Timestamp postedOn) { this.postedOn = postedOn; }
}
