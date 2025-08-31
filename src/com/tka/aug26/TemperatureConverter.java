package com.tka.aug26;

		// TODO Auto-generated method stub
		import java.util.Scanner;

		public class TemperatureConverter {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Prompt the user
		        System.out.print("Enter temperature value: ");
		        double temperature = sc.nextDouble();

		        System.out.print("Enter unit (C for Celsius, F for Fahrenheit): ");
		        char unit = sc.next().charAt(0);

		        double convertedTemp;

		        if (unit == 'C' || unit == 'c') {
		            // Celsius to Fahrenheit
		            convertedTemp = (temperature * 9/5) + 32;
		            System.out.println(temperature + "°C = " + convertedTemp + "°F");
		        } else if (unit == 'F' || unit == 'f') {
		            // Fahrenheit to Celsius
		            convertedTemp = (temperature - 32) * 5/9;
		            System.out.println(temperature + "°F = " + convertedTemp + "°C");
		        } else {
		            System.out.println("Invalid unit! Please enter C or F.");
		        }

		        sc.close();
		    }
		


	}


