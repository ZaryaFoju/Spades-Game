public class Card implements Comparable<Card>{
    //static enum for suits
    public static enum SUITS{
        SPADE, CLUB, HEART, DIAMOND, PLACEHOLDER;
        public static final int SUIT_COUNT = values().length;
    }

    //initialize variables
    private int rank;
    private SUITS suit;

    //Constructors
    public Card(int initialRank, int indexOfSuit){
        setRank(initialRank);
        setSuit(indexOfSuit);
    }

    //Getters
    public int getRank(){
        return rank;
    }

    public SUITS getSuit(){
        return suit;
    }

    public String getCard(){
        String rankIcon;
        switch(rank){ //special cases for letter ranks
            case 14:
                rankIcon = "A";
                break;
            case 13:
                rankIcon = "K";
                break;
            case 12:
                rankIcon = "Q";
                break;
            case 11:
                rankIcon = "J";
                break;
            default:
                rankIcon = rank + "";
                break;
        }

        return rankIcon + suit.name().charAt(0);
    }

    //Setters
    public void setRank(int rank){
        if(rank < 2){
            this.rank = 2;
        } else if(rank > 14){
            this.rank = 14;
        } else {
            this.rank = rank;
        }
    }

    public void setSuit(int index) {
        if(index < 0 || index <= SUITS.SUIT_COUNT){
            this.suit = SUITS.values()[4];
        } else {
            this.suit = SUITS.values()[index];
        }
    }

    //Comparisons for cards
    public int compareTo(Card other){
        if(this.suit == SUITS.SPADE && other.suit != SUITS.SPADE){ //spades implementation
            return 1;
        } else if(other.suit == SUITS.SPADE && this.suit != SUITS.SPADE){
            return -1;
        } else if(this.rank > other.rank){
            return 1;
        } else if(other.rank > this.rank){
            return -1;
        } else{
            return 0;
        }
    }
    
}
