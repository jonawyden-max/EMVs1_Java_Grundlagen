import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random randomGenerator = new Random();

        System.out.println("Hello and Welcom to my first Game with a Map.");
        System.out.println("If you want to exit the Game, write exit in the Console and press enter.");
        System.out.println("You can move with w, a, s und d after pressing a kee press enter to cunfirm.");
        System.out.println("On the Map you are the P and the # is the Border.");
        System.out.println("Ready to start? Just press enter and have fun!");
        String start = scanner.nextLine();

        int x1 = 1;
        int y1 = 1;
        int fressenX = 5;
        int fressenY = 5;
        int punkte = 0;

        while (true){

            //map with arrays
            String map[][] = {
                    {"#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," ","#"},
                    {"#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"," ","#"},
            };

            map[y1][x1] = "P";
            map[fressenY][fressenX] = "X";


            //printet Map aus
            for (int x = 0; x < map.length; x ++){
                for (int y = 0; y < map[x].length; y++){
                    System.out.print(map[x][y]);
                }
                System.out.println();
            }

            System.out.println("Next move: ");
            String move = IO.readln();

            if (move.equalsIgnoreCase("w")){
                if (y1 > 1){
                    y1 -= 1;
                }else{
                    System.out.println("You are at the Border!");
                }
            } else if (move.equalsIgnoreCase("a")) {
                if (x1 > 1){
                    x1 -= 2;
                }else{
                    System.out.println("You are at the Border!");
                }
            } else if (move.equalsIgnoreCase("s")) {
                if (y1 < 10){
                    y1 += 1;
                }else{
                    System.out.println("You are at the Border!");
                }
            } else if (move.equalsIgnoreCase("d")) {
                if (x1 < 21){
                    x1 += 2;
                }else{
                    System.out.println("You are at the Border!");
                }
            } else if (move.equalsIgnoreCase("exit")) {
                break;
            }else{
                continue;
            }

            //random generatet food
            if (x1 == fressenX && y1 == fressenY){
                punkte ++;
                fressenX = randomGenerator.nextInt(1,10);
                fressenX = 2 * fressenX + 1;
                fressenY = randomGenerator.nextInt(1,10);
            }





        }
        System.out.println("Thanks for playing, I hope you had some fun!");
        System.out.println("You got " + punkte + " points");
    }
}