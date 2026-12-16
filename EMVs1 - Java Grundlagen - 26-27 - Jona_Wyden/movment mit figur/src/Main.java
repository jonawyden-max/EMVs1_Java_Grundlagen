import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Hello and Welcom to my first Game with a Map.");
        System.out.println("If you want to exit the Game, write exit in the Console and press enter.");
        System.out.println("You can move with w, a, s und d after pressing a kee press enter to cunfirm.");
        System.out.println("Ready to start? Just press enter and have fun!");

        while (true){

            String move = IO.readln();

            if (move.equalsIgnoreCase("w")){

            } else if (move.equalsIgnoreCase("a")) {

            } else if (move.equalsIgnoreCase("s")) {

            } else if (move.equalsIgnoreCase("d")) {

            } else if (move.equalsIgnoreCase("exit")) {
                break;
            }else{
                continue;
            }

        }

    }
}