package com.app.fullLibraryProject.Model;

public class Card
{
    private long cardId;
    private String name;
    private int attack;
    private int defense;
    private String rarity;

    private int availableCards;

    public Card()
    {

    }

    public Card(long cardId, String name, int attack, int defense, String rarity,int availableCards) {
        this.cardId = cardId;
        this.name = name;
        this.attack = attack;
        this.defense = defense;
        this.rarity = rarity;
        this.availableCards = availableCards;
    }

    public int getAvailableCards() {
        return availableCards;
    }

    public void setAvailableCards(int availableCards) {
        this.availableCards = availableCards;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public long getCardId() {
        return cardId;
    }

    public void setCardId(long cardId) {
        this.cardId = cardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public String getRarity() {
        return rarity;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }

    @Override
    public String toString() {
        return "Card{" +
                "cardId=" + cardId +
                ", name='" + name + '\'' +
                ", attack=" + attack +
                ", defense=" + defense +
                ", rarity='" + rarity + '\'' +
                ", availableCards=" + availableCards +
                '}';
    }
}
