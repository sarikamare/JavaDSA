package com.java;

public class Array {
	public static void main(String args[]) {
		int marks[]=new int[3];
		marks[0]=97;//phy
		marks[1]=94;//chem
		marks[2]=98;//eng
//		System.out.println(marks);
//		System.out.println(marks[0]);
//		System.out.println(marks[1]);
//		System.out.println(marks[2]);
		//using for loop accessing Array
		for(int i=0;i<3;i++) {
			System.out.println(marks[i]);
		}
	}

}
