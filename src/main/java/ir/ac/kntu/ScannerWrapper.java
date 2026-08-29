package ir.ac.kntu;

import java.util.Scanner;

public class ScannerWrapper {
    private static final Scanner scanner = new Scanner(System.in);

    private ScannerWrapper() {
        // private constructor to prevent instantiation
    }

    public static Scanner getScanner() {
        return scanner;
    }

    public static void closeScanner() {
        scanner.close(); 
    }
}
