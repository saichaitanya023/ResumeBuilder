package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.security.CustomUserDetails;
import com.example.demo.model.Resume;
import com.example.demo.service.UserService;
import com.example.demo.util.PdfGenerator;
import com.example.demo.service.ResumeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private UserService userService;

    private User extractUserFromPrincipal(Object principal) {
        if (principal instanceof CustomUserDetails customUser) {
            return customUser.getUserEntity();
        } else if (principal instanceof OAuth2User oauth2User) {
            String email = oauth2User.getAttribute("email");
            return userService.findByEmail(email).orElse(null);
        }
        return null;
    }

    @GetMapping("/download/{id}")
    public void downloadResumePdf(@PathVariable Long id, HttpServletResponse response, Principal principal) throws IOException {
        Resume resume = resumeService.findById(id);
        if (resume == null || !resume.getUser().getUsername().equals(principal.getName())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=resume_" + id + ".pdf");

        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        switch (resume.getStyle().toLowerCase()) {
            case "classic" -> PdfGenerator.generateClassicResume(resume, baos);
            case "two-column" -> PdfGenerator.generateTwoColumnResume(resume, baos);
            case "two-column-colored" -> PdfGenerator.generateTwoColumnColoredResume(resume, baos);
            case "santiago" -> PdfGenerator.generateSantiagoResume(resume, baos);
            case "colored" -> PdfGenerator.generateColoredResume(resume, baos);
            default -> PdfGenerator.generateClassicResume(resume, baos);
        }

        response.getOutputStream().write(baos.toByteArray());
        response.getOutputStream().flush();
    }

    @GetMapping("/list")
    public String listResumes(@AuthenticationPrincipal Object principal, Model model) {
        User user = extractUserFromPrincipal(principal);
        if (user == null) {
            return "redirect:/login";
        }

        List<Resume> resumes = resumeService.findByUser(user);
        model.addAttribute("resumes", resumes);
        return "resumes-list";
    }

    @GetMapping("/ai")
    public String showResumePage() {
        return "ai";
    }

    @GetMapping("/login-success")
    public String loginSuccessRedirect() {
        return "redirect:/resume/create";
    }

    @GetMapping("/create-form")
    public String createResumeForm(@RequestParam(value = "style", required = false) String style, Model model) {
        Resume resume = new Resume();

        if (style == null || 
           (!style.equals("classic") && 
            !style.equals("two-column") && 
            !style.equals("two-column-colored") && 
            !style.equals("santiago") && 
            !style.equals("colored"))) {
            style = "classic";
        }

        resume.setStyle(style);
        model.addAttribute("resume", resume);

        return switch (style) {
            case "two-column" -> "resume-editor-two-column";
            case "two-column-colored" -> "resume-editor-two-column-colored";
            case "santiago" -> "resume-editor-santiago";
            case "colored" -> "resume-editor-colored";
            default -> "resume-editor-classic";
        };
    }

    @GetMapping("/create")
    public String showCreateResumePage() {
        return "createResume";
    }

    @PostMapping("/save")
    public String saveResume(@ModelAttribute Resume resume, @AuthenticationPrincipal Object principal) {
        User user = extractUserFromPrincipal(principal);
        if (user == null) {
            return "redirect:/login";
        }

        resume.setUser(user);
        resumeService.save(resume);
        return "redirect:/resume/list";
    }

    @GetMapping("/edit/{id}")
    public String editResume(@PathVariable Long id, @AuthenticationPrincipal Object principal, Model model) {
        User user = extractUserFromPrincipal(principal);
        Resume resume = resumeService.findById(id);

        if (user == null || resume == null || !resume.getUser().getId().equals(user.getId())) {
            return "redirect:/resume/list";
        }

        model.addAttribute("resume", resume);

        return switch (resume.getStyle()) {
            case "two-column" -> "resume-editor-two-column";
            case "two-column-colored" -> "resume-editor-two-column-colored";
            case "santiago" -> "resume-editor-santiago";
            case "colored" -> "resume-editor-colored";
            default -> "resume-editor-classic";
        };
    }

    @GetMapping("/delete/{id}")
    public String deleteResume(@PathVariable Long id, @AuthenticationPrincipal Object principal) {
        User user = extractUserFromPrincipal(principal);
        Resume resume = resumeService.findById(id);

        if (user != null && resume != null && resume.getUser().getId().equals(user.getId())) {
            resumeService.delete(id);
        }
        return "redirect:/resume/list";
    }
}
