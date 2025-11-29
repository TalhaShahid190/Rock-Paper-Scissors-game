import java.util.*;

public class roshambo {
    public static String auto_slecte() {
        Random rand = new Random();
        int randum_number = rand.nextInt(15);
        String result = "";
        if (randum_number <= 5 && randum_number >= 1) {
            result = "rock";
        } else if (randum_number <= 10 && randum_number > 5) {
            result = "paper";
        } else {
            result = "scissors";
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("java running.............");
        System.out.println("This is the Rock, paper, sessior game:");
        System.out.println("Enter sessior or rock or paper.");
        System.out.print("Make your choice:");
        String autovalue = auto_slecte();
        String user_word = sc.nextLine();
        String draw = "It's a Draw! Both picked the same.";
        String win = "You Win! Great job!";
        String loss = "oooohhhh You Lose Better luck next time!";
        System.out.println("Your move: " + user_word);
        System.out.println("Game move: " + autovalue);
        if (autovalue.equals(user_word)) {
            System.out.println(draw);
        } else if (autovalue.equals("paper")) {
            if (user_word.equals("rock")) {
                System.out.println(win);
            } else if (user_word.equals("scissors")) {
                System.out.println(win);
            }
        } else if (autovalue.equals("rock")) {
            if (user_word.equals("paper")) {
                System.out.println(loss);
            } else if (user_word.equals("scissors")) {
                System.out.println(loss);
            }
        } else if (autovalue.equals("scissors")) {
            if (user_word.equals("paper")) {
                System.out.println(loss);
            } else if (user_word.equals("rock")) {
                System.out.println(win);
            }
        } else {
            System.out.println("Invalid input! Please enter 'rock', 'paper', or 'scissors'.");
        }
    }
}
