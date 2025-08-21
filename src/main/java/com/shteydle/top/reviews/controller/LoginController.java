package com.shteydle.top.reviews.controller;

import com.shteydle.top.reviews.repository.UserRepository;
import com.shteydle.top.reviews.security.RegistrationForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class LoginController {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @Autowired
    public LoginController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage(){
        System.out.println("111111");
        return "user/login";
    }

    @PostMapping("/login")
    public String login(RegistrationForm form) {
        userRepository.save(form.toUser(passwordEncoder));
        return "redirect:/login";
    }

    @GetMapping("/register")
    public String registerForm() {
        System.out.println("111");
        return "/user/registration";
    }

    @PostMapping("/register")
    public String processRegistration(RegistrationForm form) {
        userRepository.save(form.toUser(passwordEncoder));
        return "redirect:/login";
    }

    /*@PostMapping("/register")
    public String processRegistration(@ModelAttribute UserDto userDto) {
        userRepository.save(new User(null, userDto.username(), passwordEncoder.encode(userDto.password()), userDto.fullName(), userDto.Email(), Role.USER));
        return "redirect:/login";
    }*/

}
