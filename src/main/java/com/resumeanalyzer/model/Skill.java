package com.resumeanalyzer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "job_skills")
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "Job_Title")
    private String jobTitle;

    @Column(name = "Category")
    private String category;

    @Column(name = "Education")
    private String education;

    @Column(name = "Experience")
    private String experience;

    @Column(name = "Required_Skills")
    private String requiredSkills;

    @Column(name = "Salary_Range")
    private String salaryRange;


    public Skill() {
    }


    public Integer getId() {
        return id;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCategory() {
        return category;
    }

    public String getEducation() {
        return education;
    }

    public String getExperience() {
        return experience;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public String getSalaryRange() {
        return salaryRange;
    }
}