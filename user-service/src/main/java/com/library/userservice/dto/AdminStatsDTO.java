package com.library.userservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminStatsDTO {
    private Long totalUsers;
    private Long totalBooks;
    private Long totalLoans;
    private Long activeLoans;
    private Long overdueLoans;
    private Long totalReservations;
    private Long activeReservations;
}
