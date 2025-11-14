package com.akashrauniyar.BussPass.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.akashrauniyar.BussPass.model.Route;

public interface RouteRepository extends JpaRepository<Route, Long> {
    // You can add custom query methods if needed later
}

