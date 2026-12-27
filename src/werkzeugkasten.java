public class werkzeugkasten {
    public static void main(String[]args) {
        System.out.println(istGerade(8));
        System.out.println(istGerade(7));
        System.out.println(summeBis(10));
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
}