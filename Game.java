// Rock Paper Scissors
import java.util.Random;
import java.util.Scanner;

class Game {
    int num1 = 0;
    int num2 = 0;

    Game() {
        Random rand = new Random();
        num1 = rand.nextInt(3) + 1;
    }

    void Rules() {
        System.out.println("========RULES=========");
        System.out.println("You have to enter a number between 1-3");
        System.out.println("1.Rock\n2.Paper\n3.Scissors");
    }

    void userinput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number between 1-3: ");
        num2 = sc.nextInt();
    }

    void input() {
        System.out.println("User chose: " + num2);
        System.out.println("Computer chose: " + num1);
    }

    void result() {
        if (num2 < 1 || num2 > 3) {
            System.out.println("Invalid user input");
        }
        else if (num1 == num2) {
            System.out.println("Draw!!!!");
        }
        else if ((num1 == 2 && num2 == 1) ||
                 (num1 == 3 && num2 == 2) ||
                 (num1 == 1 && num2 == 3)) {
            System.out.println("Computer Wins!!!");
        }
        else {
            System.out.println("User wins!!!!!");
        }
    }

    public static void main(String[] args) {
        System.out.println("Rock Paper Scissors Game\n");
        Game obj = new Game();
        obj.Rules();
        obj.userinput();
        obj.input();
        obj.result();
    }
}
