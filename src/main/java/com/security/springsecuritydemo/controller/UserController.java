package com.security.springsecuritydemo.controller;

import ch.qos.logback.core.model.Model;
import com.security.springsecuritydemo.model.User;
import com.security.springsecuritydemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/")
    public String index() { return "login"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/home")
    public String home() { return "home"; }

    @GetMapping("/admin")
    public String admin() { return "admin"; }

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model){
        userService.saveUser(user);
//       model.addAttribute("message","User registered successfully!");
        return "login";
    }
}
