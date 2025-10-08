package com.spring_java.spring_mvc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import com.spring_java.spring_mvc.domain.User;
import com.spring_java.spring_mvc.repository.UserRepository;
import com.spring_java.spring_mvc.service.UserService;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/")
    public String getHomePage(Model model) {
        List<User> arrayUser = this.userService.getAllUser();
        System.out.println(arrayUser);
        model.addAttribute("hieunumdum", "test");
        model.addAttribute("hieunho", "from controller with model");
        return "hello";
    }

    @RequestMapping("/admin/user")
    public String getUserPage(Model model) {
        model.addAttribute("newUser", new User());
        return "admin/user/table-user";
    }

    @RequestMapping("/admin/user/create")
    public String getCreateUserPage(Model model) {
        model.addAttribute("newUser", new User());
        return "admin/user/create";
    }

    @RequestMapping(value = "/admin/user/create", method = RequestMethod.POST)
    public String createUserPage(Model model, @ModelAttribute("newUser") User hieunumdum) {
        System.out.println("run here" + hieunumdum);
        this.userService.handleSaveUser(hieunumdum);
        return "hello";
    }

}