package com.akashrauniyar.BussPass.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "bus_passes")
public class BusPass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Each pass belongs to one user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Each pass is linked to one route
    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    private String passType; // e.g. Student, Monthly, Yearly
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // e.g. Pending, Approved, Rejected

    // Constructors
    public BusPass() {}

    public BusPass(User user, Route route, String passType, LocalDate startDate,
                   LocalDate endDate, String status) {
        this.user = user;
        this.route = route;
        this.passType = passType;
        this.startDate=startDate;
        this.endDate=endDate;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public String getPassType() {
        return passType;
    }

    public void setPassType(String passType) {
        this.passType = passType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate=startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
