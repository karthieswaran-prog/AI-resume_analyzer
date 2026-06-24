package com.resumeanalyzer.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.resumeanalyzer.model.Job;
import com.resumeanalyzer.model.Skill;
import com.resumeanalyzer.repository.JobRepository;
import com.resumeanalyzer.repository.SkillRepository;

@Service
public class ResumeAnalyzerService {

    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private JobRepository jobRepository;

    public int calculateMatch(String resumeText, String role) {

        

        Set<String> uniqueSkills = new HashSet<>();

        // =========================
        // Fetch from job_skills table
        // =========================

        List<Skill> skillRows =
                skillRepository.findByJobTitleIgnoreCase(role);

        for (Skill skill : skillRows) {

            System.out.println(
                    "Found in job_skills: "
                    + skill.getJobTitle());

            if (skill.getRequiredSkills() != null &&
                !skill.getRequiredSkills().isBlank()) {

                String[] skills =
                        skill.getRequiredSkills()
                             .split("[|,]");

                for (String s : skills) {

                    if (!s.trim().isEmpty()) {

                        uniqueSkills.add(
                                s.trim().toLowerCase()
                        );
                    }
                }
            }
        }

        // =========================
        // Fetch from karthi_project table
        // =========================

        List<Job> jobRows =
                jobRepository.findByJobTitleIgnoreCase(role);

        for (Job job : jobRows) {

          if (job.getSkillsRequired()!= null &&
    !job.getSkillsRequired().isBlank()) {

    String[] skills =
           job.getSkillsRequired()
               .split("[|,]");

    for (String s : skills) {

        if (!s.trim().isEmpty()) {

            uniqueSkills.add(
                    s.trim().toLowerCase()
            );
        }
    }
}
        }

        

        if (uniqueSkills.isEmpty()) {

            System.out.println("NO SKILLS FOUND");

            return 0;
        }

        resumeText = resumeText.toLowerCase();

        int totalSkills = 0;
        int matchedSkills = 0;

        for (String skill : uniqueSkills) {

            totalSkills++;

            if (resumeText.contains(skill)) {

                matchedSkills++;

                
            }
        }

        int score =
                (matchedSkills * 100) / totalSkills;

        

        return Math.min(score, 100);
    }

    public String generateSuggestion(int score) {

        if (score >= 80) {
            return "Excellent match. Resume strongly aligns with the role.";
        }

        if (score >= 60) {
            return "Good match. Add more projects and advanced skills.";
        }

        if (score >= 40) {
            return "Average match. Add relevant technical skills and certifications.";
        }

        if (score >= 20) {
            return "Low match. Include more role-specific skills and projects.";
        }

        return "Very low match. Resume needs significant improvement for this role.";
    }
}