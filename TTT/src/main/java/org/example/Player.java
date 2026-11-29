package org.example;

import org.example.enums.PlayerKind;
import org.example.enums.PlayerType;

public class Player {

    private String name;
    private PlayerKind playerKind;
    private PlayerType playerType;
    public Player(String name, PlayerKind playerKind, PlayerType playerType) {
        this.name = name;
        this.playerKind = playerKind;
        this.playerType = playerType;
    }

    public String getName() {
        return name;
    }

    public PlayerKind getPlayerKind() {
        return playerKind;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }
}
