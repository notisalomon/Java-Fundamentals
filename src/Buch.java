public class Buch {
    private String titel;
    private int seiten;

    public Buch (String titel, int seiten) {
        this.titel = titel;
        this.seiten = seiten;
    }

    public String getTitel() {
        return titel;
    }

    public int getSeiten() {
        return seiten;
    }

    public boolean istDick() {
        return seiten > 300;
    }



    public static void main(String[] args) {
        Buch b1 = new Buch("Java von Kopf bis Fuss", 720);
        Buch b2 = new Buch("Java for Dummies", 230);

        System.out.println(b1.getTitel() + ": hat " + b1.getSeiten() + " Seiten, also " + b1.istDick());
        System.out.println(b2.getTitel() + ": hat " + b2.getSeiten() + " Seiten, also " + b2.istDick());
    }
}