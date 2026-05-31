package com.example.demo.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Resume;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

//import ch.qos.logback.core.model.Model;

import org.springframework.ui.Model;
@Controller
public class AuthController {
	 @Autowired
	    private UserService userService;
	 @GetMapping("/")
	    public String homePage() {
	        return "home";
	    }
	    @GetMapping("/login")
	    public String loginPage() {
	        return "login"; 
	    }

	    @GetMapping("/register")
	    public String showRegistrationForm(Model model) {
	        model.addAttribute("user", new User()); 
	        return "register";
	    }
	    @GetMapping("/contactus")
	    public String showContactUs() {
	    	return "contactus";
	    }
	    @GetMapping("/aboutus")
	    public String showAboutUs() {
	    	return "aboutus";
	    }

	    // Handle registration form submission
	    @PostMapping("/register")
	    public String register(@ModelAttribute User user) {
	        userService.register(user);
	        return "redirect:/login";
	    }

	    @GetMapping("/resume/editor")
	    public String editorPage(@RequestParam String style, Model model) {
	        model.addAttribute("resume", new Resume());
	        if ("two-column".equals(style)) {
	            return "resume-editor-two-column";
	        } else {
	            return "resume-editor"; // classic
	        }
	    }

	    @GetMapping("/resumes")
	    public String resumeList() {
	    	return "resumes-list";
	    }
}

