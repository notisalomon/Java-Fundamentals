public class werkzeugkasten {
    public static void main(String[]args) {
        System.out.println(istGerade(8));
        System.out.println(istGerade(7));
        System.out.println(summeBis(10));
        System.out.println(summeGerade(10));
        System.out.println(anzahlStellen(123));
        countdown(3);
        System.out.println(max(19, 200));
        System.out.println(max(4, 9, 7));
        test(0);
    }

    public static boolean istGerade(int zahl) {
        //return zahl % 2;
        if (zahl%2==0) {
            return true;
        }
        else {
            return false;
        }
    }

    public static int summeBis(int n) {
       /* for schleife
       int sum = 0;
       for (int i = 1; i <= n; i++) {
       sum = sum + i;
       }
       return sum;
       */

        //While schleife
        int count = 1;
        int sum = 0;

        while (count <= n) {
        sum = sum + count;
        count++;
        }
        return sum;
    }

    public static int summeGerade(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (istGerade(i)) {
                sum = sum + i;
            }
        }
        return sum;
    }

    public static int anzahlStellen(int n) {
        int count = 0;
        int rest=n;
        while (rest > 0) {
            rest=rest/10;
            count++;
        }
        return count;
    }

    public static void countdown(int n) {
        do {
            System.out.print(n + " ");
            n -= 1;
        } while (n > 0);
        System.out.println("Start!");
    }

    public static int max(int n, int c) {
        int groesser = 0;
        if (n > c) {
            groesser = n;
        }
        else {
            groesser = c;
        }
        return groesser;
    }

    public static int max(int n, int c, int b) {
        return max(max(n, c), b);
    }

    public static void test(int x) {
        do { System.out.println("Hallo"); x++;}
        while (x < 3);
    }
}