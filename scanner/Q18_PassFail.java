package com.scanner;

import java.util.Scanner;

public class Q18_PassFail {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter marks: ");
		float marks = sc.nextFloat();

		if (marks >= 35)
			System.out.println("Pass");
		else
			System.out.println("Fail");
	}
}
