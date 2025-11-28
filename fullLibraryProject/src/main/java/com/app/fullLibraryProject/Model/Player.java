package com.app.fullLibraryProject.Model;

import java.time.LocalDateTime;

public class Player
{
    private long playerId;
    private String name;
    private String email;
    private String phoneNumber;
    private LocalDateTime gameStartTime;
    private LocalDateTime gameEndTime;

    public Player()
    {

    }

    public Player(long playerId, String name, String email, String phoneNumber, LocalDateTime gameStartTime, LocalDateTime gameEndTime) {
        this.playerId = playerId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.gameStartTime = gameStartTime;
        this.gameEndTime = gameEndTime;
    }

    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateTime getGameStartTime() {
        return gameStartTime;
    }

    public void setGameStartTime(LocalDateTime gameStartTime) {
        this.gameStartTime = gameStartTime;
    }

    public LocalDateTime getGameEndTime() {
        return gameEndTime;
    }

    public void setGameEndTime(LocalDateTime gameEndTime) {
        this.gameEndTime = gameEndTime;
    }

    @Override
    public String toString() {
        return "Player{" +
                "playerId=" + playerId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", gameStartTime=" + gameStartTime +
                ", gameEndTime=" + gameEndTime +
                '}';
    }
}
