package com.app.fullLibraryProject.Model;

import java.time.LocalDateTime;

public class CardsOwned
{
    private long playerId;
    private long cardId;
    private LocalDateTime dateTimeOwned;
    private LocalDateTime dateTimeReturned;
    private boolean status;
    private String reasonReturned;

    public CardsOwned(long cardId, long playerId, LocalDateTime dateTimeOwned, LocalDateTime dateTimeReturned, boolean status, String reasonReturned) {
        this.cardId = cardId;
        this.playerId = playerId;
        this.dateTimeOwned = dateTimeOwned;
        this.dateTimeReturned = dateTimeReturned;
        this.status = status;
        this.reasonReturned = reasonReturned;
    }

    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }

    public long getCardId() {
        return cardId;
    }

    public void setCardId(long cardId) {
        this.cardId = cardId;
    }

    public LocalDateTime getDateTimeOwned() {
        return dateTimeOwned;
    }

    public void setDateTimeOwned(LocalDateTime dateTimeOwned) {
        this.dateTimeOwned = dateTimeOwned;
    }

    public LocalDateTime getDateTimeReturned() {
        return dateTimeReturned;
    }

    public void setDateTimeReturned(LocalDateTime dateTimeReturned) {
        this.dateTimeReturned = dateTimeReturned;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getReasonReturned() {
        return reasonReturned;
    }

    public void setReasonReturned(String reasonReturned) {
        this.reasonReturned = reasonReturned;
    }

    @Override
    public String toString() {
        return "CardOwnedId{" +
                "playerId=" + playerId +
                ", cardId=" + cardId +
                ", dateTimeOwned=" + dateTimeOwned +
                ", dateTimeReturned=" + dateTimeReturned +
                ", status=" + status +
                ", reasonReturned='" + reasonReturned + '\'' +
                '}';
    }
}
