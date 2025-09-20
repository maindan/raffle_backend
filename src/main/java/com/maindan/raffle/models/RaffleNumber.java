package com.maindan.raffle.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "number")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RaffleNumber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long value;
    private Long price;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="raffle_id")
    private Raffle raffle;
    private Boolean available = true;
}
