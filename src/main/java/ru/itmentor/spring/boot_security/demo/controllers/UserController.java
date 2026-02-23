package ru.itmentor.spring.boot_security.demo.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.Banner;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itmentor.spring.boot_security.demo.entities.User;
import ru.itmentor.spring.boot_security.demo.service.UserService;

import java.security.Principal;

@RequiredArgsConstructor
@Controller
@RequestMapping(path ="/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public String getUserProfile(Principal principal, Model model){
        model.addAttribute("user", userService.findByUserName(principal.getName()));
        return "user/profile";
    }
}
