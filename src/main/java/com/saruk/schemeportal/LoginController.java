package com.saruk.schemeportal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String loginProcess(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session,
                               Model model) {

        Admin admin = adminRepository.findByUsername(username);

        System.out.println("Entered Username: " + username);
        System.out.println("Entered Password: " + password);

        if (admin != null) {
            System.out.println("DB Username: " + admin.getUsername());
            System.out.println("DB Password: " + admin.getPassword());
        }
       else {
            System.out.println("Admin not found in DB");
            }



        if (admin != null && passwordEncoder.matches(password, admin.getPassword())) {
            session.setAttribute("loggedInUser", username);
            return "redirect:/admin/dashboard";
        }

        model.addAttribute("error", "Invalid Username or Password");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}