package com.tat.tat.game;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Component
public class State implements CommandLineRunner {

    private Integer points;
    private Integer screen;
    private Integer currentLives;

    @Override
    public void run(String... args) throws Exception {
        points = 0;
        screen = 0;
        currentLives = 3;
    }
}
