/* package com.example.studentmanagement.controller;

import com.example.studentmanagement.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value = "error", required = false) String error,
                                @RequestParam(value = "logout", required = false) String logout,
                                Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid username or password");
        }
        if (logout != null) {
            model.addAttribute("message", "You have been logged out successfully");
        }
        return "login"; // returns the login.html view
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               Model model) {
        boolean isAuthenticated = loginService.authenticate(username, password);

        if (isAuthenticated) {
            return "redirect:/students"; // Redirect to students page on successful login
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login"; // Return to login page with error message
        }
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login?logout=true"; // Redirect to login page with a logout message
    }
}
*/
  package com.example.studentmanagement.controller;

import com.example.studentmanagement.service.LoginService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String Login(Model model) {
        return "login"; // returns the login.html view
    }

    @PostMapping("/login")
    public String processLogin(@RequestParam("username") String username,
                               @RequestParam("password") String password,
                               Model model) {
        // Logic to authenticate the user. For simplicity, let's assume this is handled by a service.

        boolean isAuthenticated = loginService.authenticate(username, password);

        if (isAuthenticated) {
            return "redirect:/students/all"; // Redirect to home page on successful login
        }
         else {
         //   model.addAttribute("error", "Invalid username or password");
            return "login"; // Return to login page with error message
        }
    }

    // Optional: Handle logout
    @GetMapping("/logout")
    public String logout() {
        // Add logic to handle logout if necessary
        return "redirect:/login?logout"; // Redirect to login page with a logout message
    }

    // Injecting the LoginService
    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }
}