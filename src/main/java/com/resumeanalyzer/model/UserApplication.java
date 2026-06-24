package com.resumeanalyzer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_applications")
public class UserApplication {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;

private String email;

@Column(name = "phone_number")
private String phoneNumber;

@Column(name = "role_applied")
private String roleApplied;

@Column(name = "quiz_score")
private Integer quizScore;

@Column(name = "resume_score")
private Integer resumeScore;

@Column(name = "total_score")
private Integer totalScore;

public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public String getPhoneNumber() {
    return phoneNumber;
}

public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
}

public String getRoleApplied() {
    return roleApplied;
}

public void setRoleApplied(String roleApplied) {
    this.roleApplied = roleApplied;
}

public Integer getQuizScore() {
    return quizScore;
}

public void setQuizScore(Integer quizScore) {
    this.quizScore = quizScore;
}

public Integer getResumeScore() {
    return resumeScore;
}

public void setResumeScore(Integer resumeScore) {
    this.resumeScore = resumeScore;
}

public Integer getTotalScore() {
    return totalScore;
}

public void setTotalScore(Integer totalScore) {
    this.totalScore = totalScore;
}


}
