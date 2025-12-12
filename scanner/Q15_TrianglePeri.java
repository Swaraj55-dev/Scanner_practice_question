package com.scanner;

import java.util.Scanner;

public class Q15_TrianglePeri {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter 3 sides: ");
	        int a = sc.nextInt();
	        int b = sc.nextInt();
	        int c = sc.nextInt();

	        int peri = a + b + c;

	        System.out.println("Perimeter = " + peri);
	    }
}
