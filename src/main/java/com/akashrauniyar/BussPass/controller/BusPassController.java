package com.akashrauniyar.BussPass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.akashrauniyar.BussPass.model.BusPass;
import com.akashrauniyar.BussPass.model.User;
import com.akashrauniyar.BussPass.model.Route;
import com.akashrauniyar.BussPass.service.BusPassService;
import com.akashrauniyar.BussPass.service.RouteService;

import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/pass")
public class BusPassController {

    @Autowired
    private BusPassService busPassService;

    @Autowired
    private RouteService routeService;

    // ✅ 1. Show apply form (user)
    @GetMapping("/apply")
    public String showApplyForm(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Route> routes = routeService.getAllRoutes();
        model.addAttribute("routes", routes);
        return "apply_pass"; // Thymeleaf: apply_pass.html
    }

    // ✅ 2. Handle pass application (user)
    @PostMapping("/apply")
    public String applyPass(@RequestParam Long routeId,
                            @RequestParam String startDate,
                            @RequestParam String endDate,
                            HttpSession session,
                            Model model) {

        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        busPassService.applyPass(user.getId(), routeId, startDate, endDate);
        model.addAttribute("message", "Pass applied successfully! Waiting for admin approval.");
        return "redirect:/pass/my"; // redirect to my passes
    }

    // ✅ 3. Show user's passes
    @GetMapping("/my")
    public String viewMyPasses(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<BusPass> passes = busPassService.getPassesByUser(user);
        model.addAttribute("passes", passes);
        return "my_passes"; // Thymeleaf: my_passes.html
    }

    // ✅ 4. Admin: view all passes
    @GetMapping("/admin")
    public String viewAllPasses(Model model) {
        List<BusPass> passes = busPassService.getAllPasses();
        model.addAttribute("passes", passes);
        return "admin_passes"; // Thymeleaf: admin_passes.html
    }

    // ✅ 5. Admin: approve or reject pass
    @PostMapping("/updateStatus")
    public String updatePassStatus(@RequestParam Long passId, @RequestParam String status) {
        busPassService.updatePassStatus(passId, status);
        return "redirect:/pass/admin";
    }
}
