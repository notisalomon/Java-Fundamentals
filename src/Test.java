public class Test {

    public static void sagHallo() {          // void: druckt selbst
        System.out.println("Hallo");
    }

    public static String gibHallo() {        // String: gibt zurück
        return "Hallo";
    }

    public static void main(String[] args) {
        sagHallo();                          // Fall 1
        System.out.println(gibHallo());      // Fall 2
    }
}