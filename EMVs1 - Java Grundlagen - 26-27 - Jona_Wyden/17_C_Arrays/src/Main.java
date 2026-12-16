public class Main {
    public static void main(String[] args) {

        System.out.println("Hello World");

        String s1 = "Leander";
        String s2 = "Elis";
        String s3 = "Elias";
        String s4 = "Juan";
        String s5 = "Adrian";
        String s6 = "Jona";
        String s7 = "Ernest";
        String s8 = "Angelo";

        String studens[] = {"Leander","Elias","Elias","Angelo","Juan","Adrian","Jona","Ernest"};
        // wird definirt    Nummer 0, Nummer 1, Nummer 2, ... bis Nummer 7 in disem Fall

        System.out.println(studens.length);

        for (int i = 0; i < (studens.length); i++){
            System.out.println(studens[i]);
        }

        System.out.println((studens[3]));
        //ein wert aus einem Array ausprinten

        String text1 = "Hallo";
        System.out.println(text1.length());
        //.length ist eine Mehtode und wir können so längne auslesen auch von Strings

        //defultwerde in Java: 0, 0.0, false und null

        int [] temperaturen = {12, 14, 9, 11, 15, 17, 13};
        for (int i = 0; i < (temperaturen.length); i++){
            System.out.println("Tag: " + i + "Temperatur: " + temperaturen[i]);
        }
        //schleife mit array

        int[] nummbers = {10, -5, 3, 7, 20, 5, 5, 13};
        for (int i = 0; i < nummbers.length; i++){
            int big = nummbers[0];
            if (nummbers[i] > big){
                big = nummbers[i++];
            }
            System.out.println(i + "  " + big);
        }
        // grögste nummer

        //int[][] sitze = new int[3][4];
        int[][] sitze = {
                {0, 1, 0, 1},
                {1, 1, 5, 0},
                {0, 0, 0, 1}
        };

        System.out.println(sitze[1][2]);
        //1 bestimmte Zahl ausprinten

        sitze[1][2] = 100;
        //wert verändert

        System.out.println(sitze[1][2]);

        for (int x = 0; x < sitze.length; x ++){
            for (int y = 0; y < sitze[x].length; y++){
                System.out.print(sitze[x][y]);
            }
            System.out.println();
        }
        //printet jede zahl aus im array
        // 2D Arrays


        System.out.println("=======================");
        System.out.println("=======================");
        System.out.println("=======================");
        System.out.println("=======================");

        //for-each schleife
        double[] noten = {5.1, 6.0, 1.8, 2.3, 4.3};
        for (int i = 0; i < noten.length; i++){
            System.out.println(noten[i]);
        }

        for (double note : noten){
            System.out.println("for each " + note);
        }
        //nochmal anschauen



    }
}