package com.numbergame;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "game_sessions")
public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int originalNumber;
    private int result1;
    private int result2;
    private LocalDateTime timestamp;

    public GameSession() {}

    public GameSession(int originalNumber, int result1, int result2, LocalDateTime timestamp) {
        this.originalNumber = originalNumber;
        this.result1 = result1;
        this.result2 = result2;
        this.timestamp = timestamp;
    }
}
