package com.scanner;

import java.util.Scanner;

public class Q19_TimeConvert {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter time in seconds: ");
		int sec = sc.nextInt();

		int min = sec / 60;
		int rem = sec % 60;

		System.out.println("Minutes = " + min);
		System.out.println("Remaining Seconds = " + rem);
	}
}
