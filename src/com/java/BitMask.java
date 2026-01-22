package com.java;

import java.util.Scanner;

public class BitMask {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int oper = sc.nextInt();

		// Get Operation
		int n = 5;
		int pos = 2;
		int bitMask = 1 << pos;
		int notBitMask = ~(bitMask);
		// int oper=1;//update bit to 1 else update bit to 0

		if ((bitMask & n) == 0) {
			System.out.println("bit was zero");
		} else {
			System.out.println("bit was one");
		}

		// Set operation
		int newNumber = bitMask | n;
		System.out.println(newNumber);

		// Clear Bit
		int newNumbers = notBitMask & n;
		System.out.println(newNumbers);

		// Update Operation
		if (oper == 1) {
			int newNumberr = bitMask | n;
			System.out.println(newNumberr);
		} else {
			int newBitMask = ~(bitMask);
			int newNumberr = newBitMask & n;
			System.out.println(newNumberr);

		}
	}

}
