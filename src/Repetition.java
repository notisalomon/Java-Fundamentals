public class Repetition {
    public static void main(String[] args) {
        //Aufgabe 1 - Datentypen, Airthmetik & Casting
        int a = 7;
        int b = 2;
        System.out.println((double) a/b);
        System.out.println(a%b); //ich verstehe die aufgabe nicht. was heisst "berechne den ganzzahligen restwert modulo der division"?

        //Aufgabe 2 - Ablaufsteuerung
        int monat = 12;
        switch (monat) {
            case 12, 1, 2:
                System.out.println("Winter");
                break;
            case 3, 4, 5:
                System.out.println("Frühling");
                break;
            case 6, 7, 8:
                System.out.println("Sommer");
                break;
            case 9, 10, 11:
                System.out.println("Herbst");
                break;
            default:
                System.out.println("Ungültiger Wert");
        }

        //Aufgabe 3 - Schleifen/Loops
        //Teil A (for)
        for (int i = 2; i <= 20; i=i + 2) {
            System.out.print(i);
            if (i < 20) {
                System.out.print(", ");
            }
        }
        System.out.println();
        //Teil B (while)
        int count = 1;
        int sum = 0;
        while (count <= 100) {
            sum = sum + count;
            count++;
        }
        System.out.println(sum);

        // Practice vom 24.12.2026
        int alter = 5;
        if (alter < 6) {
            System.out.println("gratis");
        } else if (alter < 16) {
            System.out.println("Kind: 10 CHF");
        } else if (alter < 65) {
            System.out.println("Erwachsen: 20 CHF");
        } else { System.out.println("Senior: 15 CHF");}
    }
}