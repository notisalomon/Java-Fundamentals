public class Flaeche {

    public static double flaeche(int a) {
        return (a * a);
    }

    public static double flaeche(int a, int b) {
        return (a * b);
    }

    public static void main(String[] args) {
        System.out.println(flaeche(4));      // 16.0
        System.out.println(flaeche(4, 5));   // 20.0
    }
}