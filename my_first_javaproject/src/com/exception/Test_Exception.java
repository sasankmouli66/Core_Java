package com.exception;

import java.util.Scanner;

public class Test_Exception {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Main Method Started...");

		try {
			System.out.println("Enter a number:");
			int a = sc.nextInt();

			System.out.println("Enter  b number :");
			int b = sc.nextInt();

			int c = a / b;

			System.out.println(c);
		} catch (ArithmeticException e) {
			System.out.println(e);
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("class loaded Sucessfully");
		} catch (ClassNotFoundException e) {
			System.out.println(e);
		}

	}

}
