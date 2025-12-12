package com.scanner;

import java.util.Scanner;

public class Q12_Bill {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter price: ");
		float price = sc.nextFloat();

		System.out.print("Enter quantity: ");
		int qty = sc.nextInt();

		float total = price * qty;

		System.out.println("Total Bill = " + total);
	}
}
