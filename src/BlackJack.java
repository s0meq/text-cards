import Cards.Card;
import Cards.DeckOfCards;
import Cards.DeckUtils;

import java.util.ArrayList;
import java.util.Scanner;

public class BlackJack {

    //Attributes
    private DeckOfCards deck;
    private ArrayList<Card> playerHand;
    private ArrayList<Card> dealerHand;
    private int playerPoints;
    private int dealerPoints;
    final private int MAX_SCORE = 21;

    //Constructor
    public BlackJack(DeckOfCards deck) {
        setDeck(deck);
        setPlayerPoints(0);
        setDealerPoints(0);
        startGame();
    }
    public BlackJack() {
        setPlayerPoints(0);
        setDealerPoints(0);
        startGame();
    }

    //Get Set
    public DeckOfCards getDeck() {
        return deck;
    }

    public void setDeck(DeckOfCards deck) {
        this.deck = deck;
    }

    public ArrayList<Card> getPlayerHand() {
        return playerHand;
    }

    public void setPlayerHand(ArrayList<Card> playerHand) {
        this.playerHand = playerHand;
    }

    public ArrayList<Card> getDealerHand() {
        return dealerHand;
    }

    public void setDealerHand(ArrayList<Card> dealerHand) {
        this.dealerHand = dealerHand;
    }

    public int getPlayerPoints() {
        return playerPoints;
    }

    public void setPlayerPoints(int playerPoints) {
        this.playerPoints = playerPoints;
    }

    public int getDealerPoints() {
        return dealerPoints;
    }

    public void setDealerPoints(int dealerPoints) {
        this.dealerPoints = dealerPoints;
    }

    public int getMAX_SCORE() {
        return MAX_SCORE;
    }

    //Methods
    public void startGame(){
        Scanner in = new Scanner(System.in);
        while(true) {
            System.out.print("Do you want to play? (yes, no) ");
            if (in.nextLine().trim().equalsIgnoreCase("no")) {
                break;
            } else{
                playGame();
            }
        }
    }

    public void playGame(){
        Scanner in = new Scanner(System.in);
        DeckOfCards deck = new DeckOfCards();
        DeckOfCards oldDeck = getDeck();

        /*
        1. Deal first cards (DeckUtils.dealPlayer) (DeckUtils.dealDealer)
        2. Give value to cards (DeckUtils.countPoints)
        3. print hands (DeckUtils.printHand)
        4. Hit, split, double or end

              Hit  -   add cards to hand until end or value over 21
                       and give value to cards each time new one is drawn
            Split  -   -::-
            Double -   -::-

        5. End round
         */


        // 1.
        setPlayerHand(DeckUtils.dealPlayer(deck));
        setDealerHand(DeckUtils.dealDealer(deck));

        // 2.
        setPoints();

        // 3.
        DeckUtils.printHand(getPlayerHand(), getDealerHand());
        setPoints();
        System.out.println(getPlayerPoints());

        // 4.
        String ans;
        try{
            while(true) {
                if(getPlayerPoints() >= getMAX_SCORE())
                System.out.print("Hit or end turn? (hit, end) ");
                ans = in.nextLine();
                if (ans.trim().equalsIgnoreCase("hit")) {
                    DeckUtils.addHitPlayer(deck, getPlayerHand());

                } else if (ans.trim().equalsIgnoreCase("end")){
                    setPoints();

                    break;
                }
            }
        }catch(Exception ex){
            System.out.println(ex.getMessage());
        }



        // 5.
        if(getPlayerPoints() == getMAX_SCORE()){
            System.out.println("Player wins!");
            System.out.println("#############");
            System.out.println("#Game ended!#");
            System.out.println("#############");
        } else if(getPlayerPoints() < getMAX_SCORE()){
            // TODO: dealer plays
            dealerTurn(deck);
        } else {
            System.out.println("Dealer wins!");
            System.out.println("#############");
            System.out.println("#Game ended!#");
            System.out.println("#############");
        }
    }
    private void dealerTurn(DeckOfCards deck){
        // TODO: Reveal hidden card
        while(getDealerPoints() < 17){
            System.out.println("Dealer has to draw a card for having under 17 points!");
            DeckUtils.addHitDealer(deck, getDealerHand());
            setPoints();
        }
        if (getDealerPoints() > getMAX_SCORE()){
            System.out.println("Player wins!");
            System.out.println("#############");
            System.out.println("#Game ended!#");
            System.out.println("#############");
        } else if (getDealerPoints() == getMAX_SCORE()){
            System.out.println("Dealer wins!");
            System.out.println("#############");
            System.out.println("#Game ended!#");
            System.out.println("#############");
        } else{
            if(getDealerPoints() > getPlayerPoints()){
                System.out.println("Dealer wins!");
                System.out.println("#############");
                System.out.println("#Game ended!#");
                System.out.println("#############");
            } else if (getDealerPoints() < getPlayerPoints()){
                System.out.println("Player wins!");
                System.out.println("#############");
                System.out.println("#Game ended!#");
                System.out.println("#############");
            } else{
                System.out.println("No one wins, draw!");
                System.out.println("#############");
                System.out.println("#Game ended!#");
                System.out.println("#############");
            }
        }

    }

    private void setPoints(){
        setPlayerPoints(DeckUtils.countPoints(getPlayerHand()));
        setDealerPoints(DeckUtils.countPoints(getDealerHand()));
    }
}
