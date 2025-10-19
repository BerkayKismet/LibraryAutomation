package com.library.bookservice.controller;

import com.library.bookservice.dto.ReservationDTO;
import com.library.bookservice.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationDTO> createReservation(
            @RequestParam Long userId, 
            @RequestParam Long bookId) {
        try {
            ReservationDTO reservation = reservationService.createReservation(userId, bookId);
            return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long id) {
        try {
            reservationService.cancelReservation(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}/fulfill")
    public ResponseEntity<ReservationDTO> fulfillReservation(@PathVariable Long id) {
        try {
            ReservationDTO reservation = reservationService.fulfillReservation(id);
            return ResponseEntity.ok(reservation);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReservationDTO>> getUserReservations(@PathVariable Long userId) {
        List<ReservationDTO> reservations = reservationService.getUserReservations(userId);
        return ResponseEntity.ok(reservations);
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<ReservationDTO>> getBookReservations(@PathVariable Long bookId) {
        List<ReservationDTO> reservations = reservationService.getBookReservations(bookId);
        return ResponseEntity.ok(reservations);
    }

    @PostMapping("/process-expired")
    public ResponseEntity<Void> processExpiredReservations() {
        reservationService.processExpiredReservations();
        return ResponseEntity.ok().build();
    }

    @GetMapping("/can-reserve")
    public ResponseEntity<Boolean> canUserReserve(
            @RequestParam Long userId, 
            @RequestParam Long bookId) {
        boolean canReserve = reservationService.canUserReserve(userId, bookId);
        return ResponseEntity.ok(canReserve);
    }
}
