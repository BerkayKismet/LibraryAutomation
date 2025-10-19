package com.library.bookservice.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull(message = "Kullanıcı ID'si boş olamaz")
    private Long userId;
    
    @NotNull(message = "Kitap ID'si boş olamaz")
    private Long bookId;
    
    @NotNull(message = "Rezervasyon tarihi boş olamaz")
    private LocalDateTime reservationDate;
    
    private LocalDateTime expiryDate;
    
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ReservationStatus status = ReservationStatus.ACTIVE;
    
    private Integer queuePosition;
    
    private LocalDateTime notificationSentDate;
}
