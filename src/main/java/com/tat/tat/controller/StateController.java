package com.tat.tat.controller;

import com.tat.tat.game.State;
import com.tat.tat.game.StateDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/state")
public class StateController {

    private final State gameState;

    @GetMapping
    public StateDTO getCurrentState() {
        return new StateDTO(gameState.getPoints(), gameState.getScreen(), gameState.getCurrentLives());
    }

    @PutMapping
    public StateDTO postState(@RequestBody StateDTO dto){
        if (dto.points() != null){
            gameState.setPoints(dto.points());
        }
        if (dto.screen() != null){
            gameState.setScreen(dto.screen());
        }
        if (dto.currentLives() != null){
            gameState.setCurrentLives(dto.currentLives());
        }
        return new StateDTO(gameState.getPoints(), gameState.getScreen(), gameState.getCurrentLives());
    }

}
