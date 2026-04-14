package com.tugas.deploy.controller;

import com.tugas.deploy.model.UserFormData;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AppController {

    private static final String DEFAULT_USERNAME = "admin";
    private static final String DEFAULT_PASSWORD = "20230140131"; // NIM from PDF

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session,
            Model model) {
        if (DEFAULT_USERNAME.equals(username) && DEFAULT_PASSWORD.equals(password)) {
            session.setAttribute("user", username);
            // Initialize student list in session if not exists
            if (session.getAttribute("studentList") == null) {
                session.setAttribute("studentList", new ArrayList<UserFormData>());
            }
            return "redirect:/home";
        }
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("username", session.getAttribute("user"));
        model.addAttribute("studentList", session.getAttribute("studentList"));
        return "home";
    }

    @GetMapping("/form")
    public String formPage(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("formData", new UserFormData());
        return "form";
    }

    @PostMapping("/form")
    public String submitForm(@ModelAttribute UserFormData formData, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        List<UserFormData> list = (List<UserFormData>) session.getAttribute("studentList");
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(formData);
        session.setAttribute("studentList", list);
        session.setAttribute("lastSubmitted", formData);
        return "redirect:/result";
    }

    @GetMapping("/result")
    public String resultPage(HttpSession session, Model model) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        UserFormData data = (UserFormData) session.getAttribute("lastSubmitted");
        if (data == null) {
            return "redirect:/form";
        }
        model.addAttribute("data", data);
        return "result";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
