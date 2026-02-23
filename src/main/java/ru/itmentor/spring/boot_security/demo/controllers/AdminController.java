package ru.itmentor.spring.boot_security.demo.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.thymeleaf.spring5.SpringTemplateEngine;
import ru.itmentor.spring.boot_security.demo.entities.User;
import ru.itmentor.spring.boot_security.demo.service.UserService;

import java.util.List;

@RequiredArgsConstructor
@Controller
@RequestMapping(path ="/admin")
public class AdminController {

    private final UserService userService;

    @GetMapping("/users")
    public String findAll(Model model){
        model.addAttribute("users", userService.findAll());
        return "admin/users";
    }

    @GetMapping("/users/{id}")
    public String findById(@PathVariable Long id, Model model){
        model.addAttribute("user", userService.findById(id));
        return "admin/user-details";
    }

    @GetMapping("/users/new")
    public String newUser(Model model){
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", userService.findAllRoles());
        return "admin/user-form";
    }
    @GetMapping("/users/{id}/edit")
    public String edit(@PathVariable Long id, Model model){
        model.addAttribute("user", userService.findById(id));
        model.addAttribute("allRoles", userService.findAllRoles());
        return "admin/edit";
    }
    @PostMapping("/users/delete/{id}")
    public String delete(@PathVariable Long id){
        userService.delete(id);
        return "redirect:/admin/users";
    }
    @PostMapping("/users")
    public String createUser(@RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String email,
                             @RequestParam(value = "roleIds", required = false) List<Long> roleIds) {

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);

        userService.saveWithRoles(user, roleIds);

        return "redirect:/admin/users";
    }

    @PostMapping("/users/{id}/edit")
    public String update(@PathVariable Long id, User user,
                         @RequestParam(value = "roleIds", required = false) List<Long> roleIds){
        user.setId(id);
        userService.updateWithRoles(user,roleIds);
        return "redirect:/admin/users";
    }

}