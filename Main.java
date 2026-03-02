import java.util.Random;
import java.util.Scanner;
public class blackGame{
    public static int getCardValue() {
    Random rand = new Random();
    int card = rand.nextInt(13) + 1;

    if (card >= 11) {
        return 10;
    } else if (card == 1) {
        return 11;
    } else {
        return card;
    }
}
     public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int playerTotal =  getCardValue() + getCardValue();
        int dealerTotal = getCardValue() + getCardValue();
       boolean hit = true;
       while(hit){
           System.out.println("Hit Or Stand");
           System.out.println("your score = " + playerTotal);
           String choice = scanner.nextLine();
           if(choice.equalsIgnoreCase("hit")){
               playerTotal += getCardValue();
               if(playerTotal>21) {
                   System.out.println("Bust, your score is " + playerTotal);
                   hit = false;
               }
           }
           else if(choice.equalsIgnoreCase("stand")){
               hit = false;
           }
       }
        if (playerTotal <= 21){ 
            while (dealerTotal < 17){
                dealerTotal += getCardValue();
                System.out.println("Dealer drew a card. Total: " + dealerTotal);
           }
       }
        System.out.println("\n--- Final Results ---");
        System.out.println("Your Score: " + playerTotal);
        System.out.println("Dealer Score: " + dealerTotal);

        if (playerTotal > 21) {
            System.out.println("You Busted! Dealer Wins.");
        } else if (dealerTotal > 21) {
            System.out.println("Dealer Busted! You Win! 🎉");
        } else if (playerTotal > dealerTotal) {
            System.out.println("You Win! 🏆");
        } else if (playerTotal < dealerTotal) {
            System.out.println("Dealer Wins! 🃏");
        } else {
            System.out.println("It's a Tie! (Push)");
        }
        
    }
}