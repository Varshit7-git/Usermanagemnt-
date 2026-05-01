package com.Usermanagement.userManagement.Controller;

import ch.qos.logback.core.boolex.Matcher;
import com.Usermanagement.userManagement.Entity.Student;

import com.Usermanagement.userManagement.Entity.UserAuth;
import com.Usermanagement.userManagement.Repository.StudentRepository;
import com.Usermanagement.userManagement.Repository.UserAuthRepository;
import com.Usermanagement.userManagement.Service.StudentService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;


@Controller
@RequestMapping("/students")
public class UserController {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private UserAuthRepository authRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔹 LIST
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentRepo.findAll());
        return "index";
    }

    // 🔹 STEP 1: AUTH FORM
    @GetMapping("/add")
    public String showAuthForm(Model model) {
        model.addAttribute("auth", new UserAuth());
        return "auth-form";
    }

    // 🔹 STEP 2: SAVE AUTH
    @PostMapping("/create-auth")
    public String createAuth(@ModelAttribute("auth") UserAuth auth) {

        // 🔐 Encrypt password
        auth.setPassword(passwordEncoder.encode(auth.getPassword()));

        // Save auth
        UserAuth saved = authRepo.save(auth);

        // redirect with authId
        return "redirect:/students/form?authId=" + saved.getId();
    }

    // 🔹 STEP 3: STUDENT FORM
    @GetMapping("/form")
    public String showStudentForm(@RequestParam Long authId, Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("authId", authId);
        return "student-form";
    }

    // 🔹 FINAL SAVE
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student,
                              @RequestParam Long authId) {

        UserAuth auth = authRepo.findById(authId).orElse(null);

        // 🔥 LINK
        student.setUserAuth(auth);

        studentRepo.save(student);

        return "redirect:/students";
    }
}