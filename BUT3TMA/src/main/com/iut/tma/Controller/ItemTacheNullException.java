package main.com.iut.tma.Controller;

public class ItemTacheNullException extends Exception {
    public static void error(String message) {
        System.out.println("[ERROR] " + message);
    }
}
