package com.library.bookservice.service;

import com.library.bookservice.dto.ReservationDTO;
import java.util.List;

public interface ReservationService {
    ReservationDTO createReservation(Long userId, Long bookId);
    void cancelReservation(Long reservationId);
    ReservationDTO fulfillReservation(Long reservationId);
    List<ReservationDTO> getUserReservations(Long userId);
    List<ReservationDTO> getBookReservations(Long bookId);
    void processExpiredReservations();
    void updateQueuePositions(Long bookId);
    boolean canUserReserve(Long userId, Long bookId);
}
