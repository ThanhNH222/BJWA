package com.example.employee.controller;

import com.example.employee.entity.User;
import com.example.employee.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("user", new User());

        return "index";
    }

    @PostMapping("/save")
    public String saveUser(@ModelAttribute User user,
                           Model model) {

        if (user.getName() == null || user.getName().isEmpty()) {

            model.addAttribute("error", "Name cannot be empty");
            model.addAttribute("users", userRepository.findAll());

            return "index";
        }

        if (user.getAge() == null || user.getAge() <= 0) {

            model.addAttribute("error", "Age must be greater than 0");
            model.addAttribute("users", userRepository.findAll());

            return "index";
        }

        if (user.getSalary() == null || user.getSalary() <= 0) {

            model.addAttribute("error", "Salary must be greater than 0");
            model.addAttribute("users", userRepository.findAll());

            return "index";
        }

        if (user.getId() == null &&
                userRepository.existsByName(user.getName())) {

            model.addAttribute("error", "User name already exists");
            model.addAttribute("users", userRepository.findAll());
            model.addAttribute("user", user);

            return "index";
        }

        userRepository.save(user);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

        userRepository.deleteById(id);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editUser(@PathVariable Long id,
                           Model model) {

        User user = userRepository.findById(id).orElse(null);

        model.addAttribute("user", user);
        model.addAttribute("users", userRepository.findAll());

        return "index";
    }

    @GetMapping("/search")
    public String searchUser(@RequestParam("keyword") String keyword,
                             Model model) {

        List<User> users =
                userRepository.findByNameContaining(keyword);

        model.addAttribute("users", users);
        model.addAttribute("user", new User());

        return "index";
    }
}