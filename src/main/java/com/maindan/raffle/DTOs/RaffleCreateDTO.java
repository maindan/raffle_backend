package com.maindan.raffle.DTOs;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public record RaffleCreateDTO(
        @NotBlank String description,
        @NotBlank LocalDateTime finishDate,
        @NotBlank Long NumbersQuantity,
        @NotBlank Long NumberPrice
) {
}
