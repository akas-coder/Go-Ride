package com.akashrauniyar.BussPass.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.akashrauniyar.BussPass.model.Route;
import com.akashrauniyar.BussPass.service.RouteService;

import java.util.List;

@Controller
@RequestMapping("/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    // ✅ 1. Show all routes (admin view)
//    @GetMapping("/admin")
//    public String viewAllRoutes(Model model) {
//        List<Route> routes = routeService.getAllRoutes();
//        model.addAttribute("routes", routes);
//        model.addAttribute("newRoute", new Route());
//        return "admin_routes"; // Thymeleaf: admin_routes.html
//    }
    @GetMapping("/admin")
    public String viewAllRoutes(Model model) {
        List<Route> routes = routeService.getAllRoutes();
        model.addAttribute("routes", routes);
        model.addAttribute("route", new Route()); // changed name to 'route' for easier binding in Thymeleaf
        return "admin_routes"; // page name
    }

    // ✅ 2. Add a new route (admin)
//    @PostMapping("/add")
//    public String addRoute(@ModelAttribute Route route) {
//        routeService.addRoute(route);
//        return "redirect:/routes/admin";
//
//    }
    @PostMapping("/add")
    public String addRoute(@ModelAttribute("route") Route route) {
        routeService.addRoute(route);
        return "redirect:/routes/admin";
    }

    // ✅ 3. Delete a route (admin)
    @GetMapping("/delete/{id}")
    public String deleteRoute(@PathVariable Long id) {
        routeService.deleteRoute(id);
        return "redirect:/routes/admin";
    }

    // ✅ 4. Show routes to users (for pass application)
    @GetMapping("/user")
    public String showRoutesToUser(Model model) {
        List<Route> routes = routeService.getAllRoutes();
        model.addAttribute("routes", routes);
        return "user_routes"; // Thymeleaf: user_routes.html
    }
}
