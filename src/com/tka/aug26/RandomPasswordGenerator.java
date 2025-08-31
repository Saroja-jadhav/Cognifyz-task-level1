package com.tka.aug26;
import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask user for password length
        System.out.print("Enter desired password length: ");
        int length = sc.nextInt();

        // Ask user for character types
        System.out.print("Include lowercase letters? (y/n): ");
        boolean includeLower = sc.next().equalsIgnoreCase("y");

        System.out.print("Include uppercase letters? (y/n): ");
        boolean includeUpper = sc.next().equalsIgnoreCase("y");

        System.out.print("Include numbers? (y/n): ");
        boolean includeNumbers = sc.next().equalsIgnoreCase("y");

        System.out.print("Include special characters? (y/n): ");
        boolean includeSpecial = sc.next().equalsIgnoreCase("y");

        // Define character sets
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*()-_=+[]{};:,.<>?/";

        // Build the character pool
        StringBuilder charPool = new StringBuilder();
        if (includeLower) charPool.append(lower);
        if (includeUpper) charPool.append(upper);
        if (includeNumbers) charPool.append(numbers);
        if (includeSpecial) charPool.append(special);

        // Ensure user selected at least one option
        if (charPool.length() == 0) {
            System.out.println("❌ You must select at least one character type!");
            return;
        }

        // Generate password
        Random rand = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = rand.nextInt(charPool.length());
            password.append(charPool.charAt(index));
        }

        // Display generated password
        System.out.println("\nGenerated Password: " + password);

        sc.close();
    }
}
