package com.app.fullLibraryProject.Controller;


import com.app.fullLibraryProject.Model.Card;
import com.app.fullLibraryProject.Model.CardsOwned;
import com.app.fullLibraryProject.Model.Player;
import com.app.fullLibraryProject.Service.GameService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api")
public class GameController
{
    // Create a logger instance
    private static final Logger logger = LoggerFactory.getLogger(GameController.class);

    @Autowired
    private GameService gameService;

    //=========================== Card End Points ====================== //

    // Get all Cards
    @GetMapping("/cards")
    public ResponseEntity<Collection<Card>> getAllCards()
    {
        Collection<Card> cards = gameService.getAllCards();
        logger.info("The list of cards returned" + cards);
        return new ResponseEntity<>(cards, HttpStatus.OK);
    }

    // Get a Card by ID
    @GetMapping("/cards/{id}")
    public ResponseEntity<Card> getCardById(@PathVariable long id)
    {
        Card card = gameService.getCardById(id);
        logger.info("The card returned "+ card);
        if(card != null)
        {
            return new ResponseEntity<>(card,HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(card,HttpStatus.NOT_FOUND);
        }
    }

    // Add a new Card
    @PostMapping("/cards")
    public ResponseEntity<Card> addCard(@RequestBody Card card)
    {
        gameService.addCard(card);
        logger.info("The card was added");
        return new ResponseEntity<>(card,HttpStatus.OK);
    }

    // Update a Card
    @PutMapping("/cards/{id}")
    public ResponseEntity<Card> updateCard(@PathVariable long id,@RequestBody Card updatedCard)
    {
        if(gameService.getCardById(id) == null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        updatedCard.setCardId(id);
        gameService.updateCard(updatedCard);
        logger.info("The Card has been updated " + updatedCard);
        return new ResponseEntity<>(updatedCard,HttpStatus.OK);
    }

    // Delete a Card
    @DeleteMapping("/cards/{id}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long id)
    {
        if(gameService.getCardById(id) == null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        gameService.deleteCard(id);
        logger.info("The Card has been deleted");
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // =============================== Player End Points =================== //

    // get all Players
    @GetMapping("/players")
    public ResponseEntity<Collection<Player>> getAllPlayers()
    {
        Collection<Player> players = gameService.getAllPlayers();
        logger.info("The List of Players are " + players);
        return new ResponseEntity<>(players,HttpStatus.OK);
    }

    // get a Player By Id
    @GetMapping("/players/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable long id)
    {
        Player player = gameService.getPlayerById(id);
        logger.info("The Player is " + player);
        if(player != null)
        {
            return new ResponseEntity<>(player,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // Add a new Player
    @PostMapping("/players")
    public ResponseEntity<Player> addPlayer(@RequestBody Player player)
    {
        gameService.addPlayer(player);
        logger.info("The Player has been added");
        return new ResponseEntity<>(player,HttpStatus.OK);
    }

    // Update a Player
    @PutMapping("/players/{id}")
    public ResponseEntity<Player> updatePlayer(@PathVariable long id, @RequestBody Player updatedPlayer)
    {
        if(gameService.getPlayerById(id) != null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            gameService.updatePlayer(updatedPlayer);
            logger.info("Updated Player has been Updated " + updatedPlayer);
            return new ResponseEntity<>(updatedPlayer,HttpStatus.OK);
        }
    }

    // Delete a Player
    @DeleteMapping("/players/{id}")
    public ResponseEntity<Player> deletePlayer(@PathVariable long id)
    {
        if(gameService.getPlayerById(id) != null)
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else
        {
            gameService.deletePlayer(id);
            logger.info("Deleted Player Successfully");
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }

    // ==================== CardsOwnedMethods =====================//
    // Get all Cards Owned
    @GetMapping("/cardsOwned")
    public ResponseEntity<Collection<CardsOwned>> getAllCardsOwned()
    {
        Collection<CardsOwned> cardsOwned = gameService.getAllCardsOwned();
        logger.info("All Cards has been retrived");
        return new ResponseEntity<>(cardsOwned,HttpStatus.OK);
    }

    // Give a Card to player
    @PostMapping("/cardsOwned")
    public ResponseEntity<CardsOwned> giveCardToPlayer(@RequestBody CardsOwned cardOwned)
    {
        logger.info("Request received to give card: " + cardOwned);
        gameService.getCard(cardOwned);
        logger.info("Card has been given to player");
        return new ResponseEntity<>(cardOwned, HttpStatus.OK);
    }
}
