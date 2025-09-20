package com.maindan.raffle.controllers;

import com.maindan.raffle.DTOs.RaffleCreateDTO;
import com.maindan.raffle.models.Raffle;
import com.maindan.raffle.services.RaffleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("raffle")
@RequiredArgsConstructor
public class RaffleController {
    private final RaffleService raffleService;

    @GetMapping
    public ResponseEntity<List<Raffle>> getAll(){
        List<Raffle> raffles = raffleService.findAll();
        return ResponseEntity.ok(raffles);
    }

    @PostMapping
    public ResponseEntity<Raffle> create(@RequestBody RaffleCreateDTO data){
        Raffle raffle = raffleService.createRaffle(data);
        return ResponseEntity.ok(raffle);
    }
}
