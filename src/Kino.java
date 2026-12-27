public class Kino {
    public static void main (String[] args) {
        int alter = 17;
        String wochentag = "DI";
        int bezahlterBetrag = 50;

        final int RABATT = 5;
        double preis = 0;
        // Bonus Übung: Preis pro Stunde berechnen
        int dauer= 135;

        if (dauer <61) {
            preis = 10;
        }
        else if (dauer < 121) {
            preis = 20;
        }
        else {
            preis = 30;
        }


        /*
        if (alter < 6) {
            preis = 0;
        }
        else if (alter < 16) {
            preis = 10;
        }
        else if (alter < 65) {
            preis = 20;
        }
        else {
            preis = 15;
        } */

        System.out.println("Grundpreis beträgt: " + preis);

        switch(wochentag) {
            case"DI"->preis=preis-RABATT;
            case"SA", "SO"->preis=preis+2;
        }

        System.out.println("Endgültiger Preis beträgt: " + preis);
        double rueckgeld=(bezahlterBetrag-preis);
        System.out.println("Rückgeld beträgt: " + rueckgeld);

        double rest= rueckgeld%10;
        double noten= (rueckgeld-rest) / 10;

        //double noten= rueckgeld / 10;
        //double rest= rueckgeld%10;
        System.out.println("Es werden " + noten + " 10-er Noten zurückgegeben");
        System.out.println("Der Rest von Fr. " + rest + " wird in Münzen ausgegeben");
    }
}