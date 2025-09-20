package com.maindan.raffle.repositories;

import com.maindan.raffle.models.RaffleNumber;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RaffleNumberRepository extends JpaRepository<RaffleNumber, Long> {
    Optional<List<RaffleNumber>> findAllByRaffle_id(Long id);
}
