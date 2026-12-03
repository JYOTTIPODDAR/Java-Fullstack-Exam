package com.biketaxi.admin.controller;

import com.biketaxi.captain.repository.CaptainRepository;
import com.biketaxi.ledger.service.LedgerService;
import com.biketaxi.ride.entity.Ride;
import com.biketaxi.ride.repository.RideRepository;
import com.biketaxi.rider.repository.RiderRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminDashboardController {

    private final CaptainRepository captains;
    private final RiderRepository riders;
    private final RideRepository rides;
    private final LedgerService ledger;

    public AdminDashboardController(
            CaptainRepository captains, RiderRepository riders,
            RideRepository rides, LedgerService ledger) {
        this.captains = captains;
        this.riders = riders;
        this.rides = rides;
        this.ledger = ledger;
    }

    @GetMapping("/summary")
    public DashboardSummary summary() {
        BigDecimal earnings = ledger.allEntries().stream()
                .map(entry -> entry.getAmount() == null ? BigDecimal.ZERO : entry.getAmount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new DashboardSummary(
                rides.count(),
                captains.count(),
                captains.countByApprovalStatusAndAvailable("APPROVED", true),
                riders.count(),
                earnings,
                captains.countByApprovalStatus("PENDING"));
    }

    @GetMapping("/rides")
    public List<Ride> rides() {
        return rides.findAll();
    }

    public record DashboardSummary(
            long totalRides,
            long totalCaptains,
            long onlineCaptains,
            long totalRiders,
            BigDecimal totalCaptainEarnings,
            long pendingCaptains) {
    }
}
