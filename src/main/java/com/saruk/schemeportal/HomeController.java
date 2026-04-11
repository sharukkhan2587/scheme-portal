package com.saruk.schemeportal;

import java.util.Optional;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private SchemeRepository repository;

    // 🔐 Login Check
    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("loggedInUser") != null;
    }

    // 📊 ADMIN DASHBOARD
    @GetMapping("/admin/dashboard")
    public String dashboard(Model model, HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/login";
        }

        long totalApplications = repository.count();
        long approved = repository.countByStatus("Approved");
        long rejected = repository.countByStatus("Rejected");
        long pending = repository.countByStatus("Pending");

        model.addAttribute("totalApplications", totalApplications);
        model.addAttribute("approved", approved);
        model.addAttribute("rejected", rejected);
        model.addAttribute("pending", pending);

        return "dashboard";
    }

    // 🏠 Default Page → LOGIN
    @GetMapping("/")
    public String home() {
        return "schemes";
    }

    // 📑 SCHEME LIST PAGE
    @GetMapping("/schemes")
    public String schemes() {
        return "schemes";
    }   

    // 📝 APPLY FORM PAGE
    @GetMapping("/apply-form")
    public String showForm(Model model, HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        model.addAttribute("schemeApplication", new SchemeApplication());

        return "home";
    }

    // 💾 SAVE FORM + GENERATE APPLICATION ID
    @PostMapping("/apply")
    public String submitForm(@ModelAttribute SchemeApplication schemeApplication, Model model) {

        String applicationId = "APP" + System.currentTimeMillis();

        schemeApplication.setApplicationId(applicationId);

        schemeApplication.setStatus("Pending");

        repository.save(schemeApplication);

        model.addAttribute("applicationId", applicationId);

        return "success";
    }

    // 📋 ADMIN - SHOW ALL APPLICATIONS
    @GetMapping("/applications")
    public String viewApplications(Model model, HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        List<SchemeApplication> list = repository.findAll();
        model.addAttribute("applications", list);

        return "applications";
    }

    // ❌ DELETE
    @GetMapping("/delete/{id}")
    public String deleteApplication(@PathVariable Long id, HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        repository.deleteById(id);

        return "redirect:/applications";
    }

    // ✏ EDIT PAGE
    @GetMapping("/edit/{id}")
    public String editApplication(@PathVariable Long id, Model model, HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        Optional<SchemeApplication> optional = repository.findById(id);

        if (optional.isPresent()) {

            model.addAttribute("schemeApplication", optional.get());

            return "edit";
        }

        return "redirect:/applications";
    }

    // 🔄 UPDATE
    @PostMapping("/update")
    public String updateApplication(@ModelAttribute SchemeApplication schemeApplication,
                                    HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        repository.save(schemeApplication);

        return "redirect:/applications";
    }

    // ✅ APPROVE
    @GetMapping("/approve/{id}")
    public String approveApplication(@PathVariable Long id, HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        Optional<SchemeApplication> optional = repository.findById(id);

        if (optional.isPresent()) {

            SchemeApplication app = optional.get();

            app.setStatus("Approved");

            repository.save(app);
        }

        return "redirect:/applications";
    }

    // ❌ REJECT
    @GetMapping("/reject/{id}")
    public String rejectApplication(@PathVariable Long id, HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        Optional<SchemeApplication> optional = repository.findById(id);

        if (optional.isPresent()) {

            SchemeApplication app = optional.get();

            app.setStatus("Rejected");

            repository.save(app);
        }

        return "redirect:/applications";
    }

    // 🔍 SEARCH
    @GetMapping("/search")
    public String searchApplication(@RequestParam String keyword,
                                    Model model,
                                    HttpSession session) {

        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }

        List<SchemeApplication> list1 = repository.findByNameContainingIgnoreCase(keyword);

        List<SchemeApplication> list2 = repository.findByEmailContainingIgnoreCase(keyword);

        list1.addAll(list2);

        model.addAttribute("applications", list1);

        return "applications";
    }

    // 🔎 STATUS PAGE
    @GetMapping("/status")
    public String statusPage() {
        return "status";
    }

    // 🔎 CHECK STATUS BY APPLICATION ID
    @GetMapping("/check-status")
    public String checkStatus(@RequestParam String id, Model model) {

        SchemeApplication app = repository.findByApplicationId(id);

        if (app != null) {
            model.addAttribute("status", app.getStatus());
        } else {
            model.addAttribute("status", "Application Not Found");
        }

        return "status";
    }

//scheme search
@GetMapping("/search-scheme")
public String searchScheme(@RequestParam String keyword, Model model) {

   
    model.addAttribute("search", keyword);

    return "schemes";
}

}