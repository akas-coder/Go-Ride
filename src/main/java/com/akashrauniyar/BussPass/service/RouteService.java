package com.akashrauniyar.BussPass.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.akashrauniyar.BussPass.model.Route;
import com.akashrauniyar.BussPass.repository.RouteRepository;

@Service
public class RouteService {

    @Autowired
    private RouteRepository routeRepository;

    // Add a new route
    public void addRoute(Route route) {
        routeRepository.save(route);
    }

    // Get all routes
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }

    // Get a route by ID
    public Route getRouteById(Long id) {
        return routeRepository.findById(id).orElse(null);
    }

    // Delete a route
    public void deleteRoute(Long id) {
        routeRepository.deleteById(id);
    }
}

