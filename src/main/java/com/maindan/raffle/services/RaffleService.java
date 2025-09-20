package com.maindan.raffle.services;

import com.maindan.raffle.DTOs.RaffleCreateDTO;
import com.maindan.raffle.models.Raffle;
import com.maindan.raffle.models.RaffleNumber;
import com.maindan.raffle.repositories.RaffleNumberRepository;
import com.maindan.raffle.repositories.RaffleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RaffleService {
    private final RaffleRepository raffleRepository;
    private final RaffleNumberRepository raffleNumberRepository;

    public List<Raffle> findAll() {
        return raffleRepository.findAll();
    }

    @Transactional
    public Raffle createRaffle(RaffleCreateDTO data) {
        Raffle raffle = new Raffle();
        raffle.setDescription(data.description());
        raffle.setFinishDate(data.finishDate());
        raffle.setNumbersQuantity(data.NumbersQuantity());
        raffle.setNumberPrice(data.NumberPrice());

        raffleRepository.save(raffle);

        List<RaffleNumber> raffleNumbers = new ArrayList<>();
        for(int i = 1; i <= data.NumbersQuantity(); i++) {
            RaffleNumber number = new RaffleNumber();
            number.setValue((long) i);
            number.setRaffle(raffle);
            number.setPrice(data.NumberPrice());
            raffleNumberRepository.save(number);
            raffleNumbers.add(number);
        }

        raffle.setNumbers(raffleNumbers);
        raffleRepository.save(raffle);

        return raffle;
    }
}
