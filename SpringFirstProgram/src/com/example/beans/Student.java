package com.example.beans;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Student
{
    private String name;
    private int roll;
    private List<String> skills;
    private Set<String> certifications;
    private Map<String,String> projects;
    private Properties contact;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Set<String> getCertifications() {
        return certifications;
    }

    public void setCertifications(Set<String> certifications) {
        this.certifications = certifications;
    }

    public Map<String, String> getProjects() {
        return projects;
    }

    public void setProjects(Map<String, String> projects) {
        this.projects = projects;
    }

    public Properties getContact() {
        return contact;
    }

    public void setContact(Properties contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return "Student{" +
                "\n name='" + name + '\'' +
                "\n, roll=" + roll +
                "\n, skills=" + skills +
                "\n, certifications=" + certifications +
                "\n, projects=" + projects +
                "\n, contact=" + contact +
                '}';
    }
}
