package com.resumeanalyzer.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.resumeanalyzer.model.QuizQuestion;
import com.resumeanalyzer.model.UserApplication;
import com.resumeanalyzer.repository.JobRepository;
import com.resumeanalyzer.repository.QuizRepository;
import com.resumeanalyzer.repository.SkillRepository;
import com.resumeanalyzer.repository.UserApplicationRepository;
import com.resumeanalyzer.service.PdfService;
import com.resumeanalyzer.service.ResumeAnalyzerService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ResumeController {


@Autowired
private ResumeAnalyzerService service;

@Autowired
private UserApplicationRepository userApplicationRepository;

@Autowired
private JobRepository jobRepository;

@Autowired
private SkillRepository skillRepository;

@Autowired
private QuizRepository quizRepository;

@Autowired
private PdfService pdfService;

@GetMapping("/")
public String showHome(Model model) {

    List<String> jobs = new ArrayList<>();

    jobs.addAll(
            skillRepository.findAll()
                    .stream()
                    .map(skill -> skill.getJobTitle())
                    .toList()
    );

    jobs.addAll(
            jobRepository.findAll()
                    .stream()
                    .map(job -> job.getJobTitle())
                    .toList()
    );

    List<String> sortedJobs = jobs.stream()
            .filter(title -> title != null && !title.trim().isEmpty())
            .distinct()
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .toList();

    model.addAttribute("jobs", sortedJobs);

    return "index";
}

@PostMapping("/analyze")
public String analyzeResume(
        @RequestParam("resume") MultipartFile file,
        @RequestParam("role") String role,
        @RequestParam("name") String name,
        @RequestParam("email") String email,
        @RequestParam("phoneNumber") String phoneNumber,
        Model model,
        HttpSession session) {

    String resumeText = pdfService.extractText(file);

    int resumeScore = service.calculateMatch(resumeText, role);

    session.setAttribute("resumeScore", resumeScore);
    session.setAttribute("role", role);

    session.setAttribute("name", name);
    session.setAttribute("email", email);
    session.setAttribute("phoneNumber", phoneNumber);

    System.out.println("Stored Resume Score = "
            + session.getAttribute("resumeScore"));

    List<QuizQuestion> questions =
            quizRepository.findRandomQuestions(role);

    session.setAttribute("questions", questions);

    model.addAttribute("questions", questions);

    return "quiz";
}

@PostMapping("/submitQuiz")
public String submitQuiz(
        @RequestParam Map<String, String> answers,
        HttpSession session,
        Model model) {

    int resumeScore =
            (Integer) session.getAttribute("resumeScore");

    String role =
            (String) session.getAttribute("role");

    String name =
            (String) session.getAttribute("name");

    String email =
            (String) session.getAttribute("email");

    String phoneNumber =
            (String) session.getAttribute("phoneNumber");

    @SuppressWarnings("unchecked")
    List<QuizQuestion> questions =
            (List<QuizQuestion>) session.getAttribute("questions");

    int correct = 0;

    for (QuizQuestion q : questions) {

        String userAnswer =
                answers.get("q" + q.getId());

        if (userAnswer != null &&
                q.getCorrectAnswer() != null &&
                userAnswer.trim().equalsIgnoreCase(
                        q.getCorrectAnswer().trim())) {

            correct++;
        }
    }

    int quizScore = (correct * 100) / questions.size();

    int finalScore =
            (resumeScore + quizScore) / 2;

    UserApplication application = new UserApplication();

    application.setName(name);
    application.setEmail(email);
    application.setPhoneNumber(phoneNumber);
    application.setRoleApplied(role);
    application.setQuizScore(quizScore);
    application.setResumeScore(resumeScore);
    application.setTotalScore(finalScore);

    userApplicationRepository.save(application);

    model.addAttribute("role", role);
    model.addAttribute("resumeScore", resumeScore);
    model.addAttribute("quizScore", quizScore);
    model.addAttribute("finalScore", finalScore);

    return "result";
}


}
