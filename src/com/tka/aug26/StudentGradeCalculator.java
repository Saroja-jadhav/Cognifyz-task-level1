package com.tka.aug26;

	import java.util.Scanner;

	public class StudentGradeCalculator {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Ask for number of grades
	        System.out.print("Enter the number of grades: ");
	        int n = sc.nextInt();

	        double[] grades = new double[n];
	        double sum = 0;

	        // Input grades
	        for (int i = 0; i < n; i++) {
	            System.out.print("Enter grade " + (i + 1) + ": ");
	            grades[i] = sc.nextDouble();
	            sum += grades[i];
	        }

	        // Calculate average
	        double average = sum / n;

	        // Display result
	        System.out.println("\n--- Student Grade Report ---");
	        System.out.println("Total grades entered: " + n);
	        System.out.println("Average grade: " + average);

	        // Optionally: show performance
	        if (average >= 90) {
	            System.out.println("Performance: Excellent 🎉");
	        } else if (average >= 75) {
	            System.out.println("Performance: Good 👍");
	        } else if (average >= 50) {
	            System.out.println("Performance: Average 🙂");
	        } else {
	            System.out.println("Performance: Poor ❌");
	        }

	        sc.close();
	    }
	

}
