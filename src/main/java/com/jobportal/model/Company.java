package com.jobportal.model;

public class Company {
    private int id;
    private int recruiterId;
    private String name;
    private String location;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getRecruiterId() { return recruiterId; }
    public void setRecruiterId(int recruiterId) { this.recruiterId = recruiterId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
