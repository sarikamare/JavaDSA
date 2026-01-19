package com.java;

import java.util.Scanner;

public class Functions {
	public static void MyName(String name) {
		System.out.println(name);
		return;
		
	}
	
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		String name=sc.next();
			
		Functions f1=new Functions();
		f1.MyName(name);
		
	}

}
