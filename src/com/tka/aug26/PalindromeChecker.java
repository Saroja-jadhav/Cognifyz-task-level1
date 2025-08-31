package com.tka.aug26;

import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            // Take input
            System.out.print("\nEnter a word or phrase (or type 'exit' to quit): ");
            String input = sc.nextLine();

            // Exit condition
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("👋 Exiting program. Goodbye!");
                break;
            }

            // Preprocess: remove spaces, punctuation, and convert to lowercase
            String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

            // Check palindrome
            boolean isPalindrome = true;
            int left = 0, right = cleaned.length() - 1;

            while (left < right) {
                if (cleaned.charAt(left) != cleaned.charAt(right)) {
                    isPalindrome = false;
                    break;
                }
                left++;
                right--;
            }

            // Display result
            if (isPalindrome) {
                System.out.println("✅ The input is a palindrome.");
            } else {
                System.out.println("❌ The input is not a palindrome.");
            }
        }

        sc.close();
    }
}
