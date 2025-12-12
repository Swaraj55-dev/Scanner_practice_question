package com.scanner;

import java.util.Scanner;

public class Q13_Employee {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter employee name: ");
		String name = sc.nextLine();

		System.out.print("Enter employee id: ");
		int id = sc.nextInt();

		System.out.print("Enter salary: ");
		float sal = sc.nextFloat();

		System.out.println("----- Employee Details -----");
		System.out.println("Name: " + name);
		System.out.println("ID: " + id);
		System.out.println("Salary: " + sal);
	}
}
