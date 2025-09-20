package com.maindan.raffle.repositories;

import com.maindan.raffle.models.Raffle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RaffleRepository extends JpaRepository<Raffle, Long> {
}
