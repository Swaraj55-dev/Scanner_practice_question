package com.scanner;
import java.util.Scanner;
public class Q7_Rectangle {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        int l = sc.nextInt();

        System.out.print("Enter width: ");
        int w = sc.nextInt();

        int area = l * w;
        System.out.println("Area = " + area);
    }
}
