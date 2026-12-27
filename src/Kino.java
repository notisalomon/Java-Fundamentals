public class Kino {
    public static void main (String[] args) {
        int alter = 17;
        String wochentag = "DI";
        int bezahlterBetrag = 50;

        final int RABATT = 5;
        int preis = 0;
        double dauer= (double)135 / 60;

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
        }

        System.out.println("Grundpreis beträgt: " + preis);

        switch(wochentag) {
            case"DI"->preis=preis-RABATT;
            case"SA", "SO"->preis=preis+2;
        }

        System.out.println("Endgültiger Preis beträgt: " + preis);
        System.out.printf("Preis pro h beträgt: %.2f%n", (preis/dauer));
        int rueckgeld=(bezahlterBetrag-preis);
        System.out.println("Rückgeld beträgt: " + rueckgeld);

        int noten= rueckgeld / 10;
        int rest= rueckgeld%10;
        System.out.println("Es werden " + noten + " 10-er Noten zurückgegeben");
        System.out.println("Der Rest von Fr. " + rest + " wird in Münzen ausgegeben");
    }
}