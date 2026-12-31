import java.util.Arrays;

public class CardTest {
    public static void main(String[] args){
        Card[][] deck = new Card[13][4];
        int suitCount = Card.SUITS.SUIT_COUNT;

        for(int i = 0; i < 13; i++){
            for(int j = 0; j < suitCount - 1; j++){
                deck[i][j] = new Card(i + 2, j); //score starts from 2 up
            }
        }


        System.out.println("CURRENT DECK");
        System.out.println();
        for(Card[] column: deck){
            for(Card card: column){
                System.out.print(card.getCard() + " ");
            }
            System.out.println();
        }
    }
}
