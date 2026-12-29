public class AnzahlStellen {
    public static void main(String[] args) {
        System.out.println(anzahlStellen(48213));
        System.out.println(anzahlStellen(7));
        System.out.println(anzahlStellen(10));

    }

    public static int anzahlStellen(int a) {
        int divi = 0;
        int rest = a;

        while (rest > 0) {
            rest = rest/10;
            divi++;
        } return divi;
    }
}