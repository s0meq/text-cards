import Cards.Card;
import Cards.DeckOfCards;
import Cards.DeckUtils;
import Cards.info.Ranks;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        title();
        /*
        Scanner in = new Scanner(System.in);
        deckOfCards.shuffleDeck(deckOfCards.getDeck());
        title();

        ArrayList<Card> dealerCards = DeckUtils.dealDealer(deckOfCards);
        ArrayList<Card> playerCards = DeckUtils.dealPlayer(deckOfCards);
        System.out.println("VvvvvvvvvvvvvvvvvvvvvvvvvvV");
        DeckUtils.printHand(playerCards, dealerCards);
        //deckOfCards.printDeck(deckOfCards.getShuffledDeck()); // Debug
        */
        BlackJack blackJack = new BlackJack();


    }

    public static void title(){

        System.out.println("T-_______-_________-____-____-____-T");
        System.out.println("| You are about to play BLACKJACK. |");
        System.out.println("|_-------_---------_----_----_----_|");
    }
}