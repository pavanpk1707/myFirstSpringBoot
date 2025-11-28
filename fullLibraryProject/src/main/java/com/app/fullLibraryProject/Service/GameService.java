package com.app.fullLibraryProject.Service;

import com.app.fullLibraryProject.Model.Card;
import com.app.fullLibraryProject.Model.CardsOwned;
import com.app.fullLibraryProject.Model.Player;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class GameService
{
    private Map<Long, Card> cards = new HashMap<Long,Card>();
    private Map<Long, Player> players = new HashMap<Long,Player>();
    private Map<Long, CardsOwned> cardsOwnedRecords = new HashMap<Long,CardsOwned>();

    // ========================== Card Methods ========================//

    // Get all Cards
    public Collection<Card> getAllCards()
    {
        return cards.values();
    }

    // Get a card by ID
    public Card getCardById(Long id)
    {
        return cards.get(id);
    }

    // Add a new Card
    public void addCard(Card card)
    {
        cards.put(card.getCardId(), card);
    }

    // update a Card
    public void updateCard(Card updatedCard)
    {
        cards.put(updatedCard.getCardId(), updatedCard);
    }

    // delete a Card
    public void deleteCard(long id)
    {
        cards.remove(id);
    }

    // =========================== Player methods ==================== //
    // get all players
    public Collection<Player> getAllPlayers()
    {
        return players.values();
    }

    // get a player by Id
    public Player getPlayerById(long id)
    {
        return players.get(id);
    }

    // Add a new Player
    public void addPlayer(Player newPlayer)
    {
        players.put(newPlayer.getPlayerId(), newPlayer);
    }

    // Update a Player
    public void updatePlayer(Player updatedPlayer)
    {
        players.put(updatedPlayer.getPlayerId(), updatedPlayer);
    }

    // delete a Player
    public void deletePlayer(long id)
    {
        players.remove(id);
    }

    // =================== CardsOwned Methods ======================= //
    // Get all cardsOwned
    public Collection<CardsOwned> getAllCardsOwned()
    {
        return cardsOwnedRecords.values();
    }

    // Give a card to player
    public void getCard(CardsOwned cardOwned)
    {
        System.out.println(cardOwned);
        cardOwned.setDateTimeOwned(LocalDateTime.now());
        cardOwned.setDateTimeReturned(LocalDateTime.now().plusHours(1));
        cardsOwnedRecords.put(cardOwned.getCardId(),cardOwned);
        // Decrease the number of cards
        System.out.println("cardOwned.getCardId() " + cardOwned.getCardId());
        System.out.println("card " + cards.get(cardOwned.getCardId()));
        Card card = cards.get(cardOwned.getCardId());
        card.setAvailableCards((card.getAvailableCards() - 1));
    }

}
