import java.util.Random;
import java.util.Scanner;
public class StonepaperScissor {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 0 for Rock , 1 for Paper , 2 for Scissor : ");
        int userInput = sc.nextInt();

        Random random = new Random();
        int computerInput = random.nextInt(3);

        String[]choices = {"Rock","Paper","Scissor"};
        System.out.println("You chose :"+choices[userInput]);
        System.out.println("computer choose: "+computerInput );

        if(userInput == computerInput){
            System.out.println("Draw");
        }

        else if(userInput == 0 && computerInput == 2 || userInput == 2 && computerInput == 1 || userInput == 1 && computerInput == 0){
            System.out.println("You Win!!");


        }
        else{
            System.out.println("computer Wins!!");
        }
    }
}
