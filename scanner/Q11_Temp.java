package com.scanner;

import java.util.Scanner;

public class Q11_Temp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter temperature in Celsius: ");
		float c = sc.nextFloat();

		float f = (c * 9 / 5) + 32;

		System.out.println("Fahrenheit = " + f);
	}
}
