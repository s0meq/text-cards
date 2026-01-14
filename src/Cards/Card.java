package Cards;

import Cards.info.Ranks;
import Cards.info.Suits;

public class Card {
    final private Suits suit;
    final private Ranks rank;
    private int value;

    protected Card(Suits suit, Ranks rank) {
        this.suit = suit;
        this.rank = rank;
    }

    public Suits getSuit() {
        return suit;
    }

    public Ranks getRank() {
        return rank;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override
    public String toString() {
        if(getRank() == Ranks.ACE){
            return getRank().toString() + " of " + getSuit().toString() + ", value of 1 or 11";
        } else{
            return getRank().toString() + " of " + getSuit().toString() + ", value of " + getValue();
        }
    }
}
