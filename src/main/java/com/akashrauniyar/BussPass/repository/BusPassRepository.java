package com.akashrauniyar.BussPass.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.akashrauniyar.BussPass.model.BusPass;
import com.akashrauniyar.BussPass.model.User;

public interface BusPassRepository extends JpaRepository<BusPass, Long> {
    // Fetch all passes for a specific user
    List<BusPass> findByUser(User user);
}
