public class Bankkonto {
    private String inhaber;
    private double saldo;

    public Bankkonto(String inhaber, double saldo) {
        if (saldo < 0) {
            saldo = 0;
        }

        this.inhaber = inhaber;
        this.saldo = saldo;
    }

    public String getInhaber() {
        return inhaber;
    }

    public double getSaldo() {
        return saldo;
    }

    public void einzahlen(double betrag) {
        if (betrag > 0) {
            saldo = saldo + betrag;
        }
    }

    public void einzahlen(String betragText) {
        double parsed = Double.parseDouble(betragText);
        einzahlen(parsed);
    }

    public boolean abheben(double betrag) {
        if ((saldo-betrag) >= 0) {
            saldo=saldo - betrag;
            return true;
        }

        else { return false;}
    }

    public static void main(String[] args) {
    }
}