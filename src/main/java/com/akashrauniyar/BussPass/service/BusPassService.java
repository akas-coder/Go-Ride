package com.akashrauniyar.BussPass.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import com.akashrauniyar.BussPass.model.BusPass;
import com.akashrauniyar.BussPass.model.User;
import com.akashrauniyar.BussPass.model.Route;
import com.akashrauniyar.BussPass.repository.BusPassRepository;
import com.akashrauniyar.BussPass.repository.UserRepository;
import com.akashrauniyar.BussPass.repository.RouteRepository;

@Service
public class BusPassService {

    @Autowired
    private BusPassRepository busPassRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RouteRepository routeRepository;

    // Apply for a new bus pass
    public void applyPass(Long userId, Long routeId, String startDate, String endDate) {
        User user = userRepository.findById(userId).orElse(null);
        Route route = routeRepository.findById(routeId).orElse(null);

        if (user != null && route != null) {
            BusPass pass = new BusPass();
            pass.setUser(user);
            pass.setRoute(route);

            // Convert String to LocalDate (ISO format: yyyy-MM-dd)
            pass.setStartDate(LocalDate.parse(startDate));
            pass.setEndDate(LocalDate.parse(endDate));

            pass.setStatus("PENDING");
            busPassRepository.save(pass);
        }
    }

    // Get all passes for a specific user
    public List<BusPass> getPassesByUser(User user) {
        return busPassRepository.findByUser(user);
    }

    // Get all passes (for admin)
    public List<BusPass> getAllPasses() {
        return busPassRepository.findAll();
    }

    // Update pass status (admin approval)
    public void updatePassStatus(Long passId, String status) {
        BusPass pass = busPassRepository.findById(passId).orElse(null);
        if (pass != null) {
            pass.setStatus(status);
            busPassRepository.save(pass);
        }
    }
}
