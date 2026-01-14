package Cards;

import Cards.info.Ranks;
import java.util.ArrayList;

public class DeckUtils {
    // General draw card method
    private static Card drawCard(DeckOfCards deck){
        ArrayList<Card> cards = deck.getShuffledDeck();
        Card drawnCard = cards.getFirst();

        cards.remove(drawnCard);

        return drawnCard;
    }

    // Hit player
    public static void addHitPlayer(DeckOfCards deck, ArrayList<Card> hand){
        hand.add(drawCard(deck));
        countPoints(hand);
        printHand(hand, null);
    }
    // Hit dealer
    public static void addHitDealer(DeckOfCards deck, ArrayList<Card> hand){
        hand.add(drawCard(deck));
        countPoints(hand);
        printHand(null, hand);
    }

    // Deal first cards to player using drawCard method
    public static ArrayList<Card> dealPlayer(DeckOfCards deck){
        ArrayList<Card> playerCards = new ArrayList<>();
        playerCards.add(drawCard(deck));
        playerCards.add(drawCard(deck));
        return playerCards;
    }

    // Deal first cards to player using drawCard method
    public static ArrayList<Card> dealDealer(DeckOfCards deck){
        ArrayList<Card> dealerCards = new ArrayList<>();
        dealerCards.add(drawCard(deck));
        dealerCards.add(drawCard(deck));
        return dealerCards;
    }

    // Print cards in hand
    public static void printHand(ArrayList<Card> playerCards, ArrayList<Card> dealerCards){
        if (playerCards != null) {
            if (!playerCards.isEmpty()){
                System.out.println("----------------------------");
                System.out.println("- Player cards: -");
                for (Card c : playerCards){
                    System.out.println(c.toString());
                }
                System.out.println("# Player Total: " + countPoints(playerCards) + " #");
            }
        }
        System.out.println("----------------------------");
        if (dealerCards != null) {
            if (!dealerCards.isEmpty()){
                System.out.println("- Dealer cards: -");
                for (Card c : dealerCards){
                    System.out.println(c.toString());
                }
                System.out.println("# Dealer Total: " + countPoints(dealerCards) + " #");
                System.out.println("----------------------------");
            }
        }
    }

    // Count points in hand
    public static int countPoints(ArrayList<Card> hand){
        int aces = 0;
        int points = 0;

        // Loop through hand and count aces and then points for all the other cards
        for (Card c : hand){
            if(c.getRank().equals(Ranks.ACE)){
                aces++;
            } else{
                setValueToCard(c, false);
                points += c.getValue();
            }
        }

        // If aces, add points to aces based on previous points
        if(aces == 1) {
            if (points > 10) {

                for (Card c : hand) {
                    if (c.getRank().equals(Ranks.ACE)) {
                        setValueToCard(c, false);
                        points += c.getValue();
                    }
                }
            } else{
                for (Card c : hand) {
                    if (c.getRank().equals(Ranks.ACE)) {
                        setValueToCard(c, true);
                        points += c.getValue();
                    }
                }
            }
        }
        return points;
    }


    // Calculate points that are being held in hand (old)
    /*
    public static int getPointsInHand(ArrayList<Card> hand, int pointsInHand){
        for(Card c : hand){
            int points = setValueToCard(c);
            if (pointsInHand <= 10 && points == 1){
                points += 10;
            }
            pointsInHand += points;
        }
        return pointsInHand;
    }

     */

    // Set value to cards
    private static void setValueToCard(Card card, boolean isBiggerAce){
        int rankValue = 1;
        for (Ranks r : Ranks.values()){
            if(card.getRank().equals(r)) {
                if(r.equals(Ranks.ACE) && isBiggerAce){
                    card.setValue(11);
                } else{
                    card.setValue(Math.min(rankValue, 10));
                }

            }else{
                rankValue++;
            }
        }
    }

    // TODO: Check split
    // TODO: Check double
    // TODO: Check Win
    // TODO: Check Dealer CanHit
}
