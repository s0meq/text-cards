package Cards;

import Cards.info.Ranks;
import Cards.info.Suits;

import java.util.ArrayList;


public class DeckOfCards {

    // Attributes
     private ArrayList<Card> deck = new ArrayList<>(52);
     private ArrayList<Card> shuffledDeck = new ArrayList<>(52);

     // Constructor
    public DeckOfCards(){
        setDeck(deck);
        addCards();
        shuffleDeck(getDeck());
    }


    // GET and SET
    public void setDeck(ArrayList<Card> deck) {
        this.deck = deck;
    }

    public ArrayList<Card> getDeck() {
        return deck;
    }

    public ArrayList<Card> getShuffledDeck() {
        return shuffledDeck;
    }

    public void setShuffledDeck(ArrayList<Card> shuffledDeck) {
        this.shuffledDeck = shuffledDeck;
    }

    // Add cards to deck ordered
    private void addCards(){
        ArrayList<Card> deck = getDeck();
        for (Suits suit : Suits.values()){
            if (suit.equals(Suits.DIAMONDS) || suit.equals(Suits.SPADES)){

                for (int i = 12; i >= 0 ; i--) {
                    Ranks[] ranks = Ranks.values();
                    Card card = new Card(suit, ranks[i]);
                    deck.add(card);
                }

            } else{
                for (Ranks rank : Ranks.values()){
                    Card card = new Card(suit, rank);
                    deck.add(card);
                }
            }
        }
        setDeck(deck);
        //System.out.println("Deck made with new method!");
        //printDeck(deck);
    }

    // Debug method
    public void printDeck(ArrayList<Card> printableDeck){
        System.out.println("----------------------");
        System.out.println("-----DECK OF CARDS----");
        System.out.println("----------------------");
        for(Card c : printableDeck){
            System.out.println(c.toString());
        }
        System.out.println("----------------------");
    }

    // Shuffle the cards by picking a card from a random position
    // and adding it to a "shuffled deck"
    public void shuffleDeck(ArrayList<Card> oDeck){
        ArrayList<Card> sDeck = getShuffledDeck();
        ArrayList<Integer> ints = new ArrayList<>(52);
        for (int i = 0; i < 52; i++) {
            int randomPosition;
            do {
                randomPosition = (int) (Math.random() * 52);
            } while (ints.contains(randomPosition));
            sDeck.add(i, oDeck.get(randomPosition));
            ints.add(randomPosition);
        }
        //System.out.println("Cards shuffled successfully!");
        //printDeck(sDeck);
        setShuffledDeck(sDeck);
    }
}
