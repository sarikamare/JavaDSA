package com.java;

import java.util.Scanner;

public class Strings {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Scanner sc=new Scanner(System.in);
//		String name=sc.nextLine(); 
//		System.out.println("your name:"+name);
		// concatenation
//		String firstName="sarika";
//		String lastName="mare";
//		String fullName=firstName + " " + lastName;
//		System.out.println(fullName);
//		
		//Length
		//System.out.println(fullName.length());
		
		
		//charAt
//		for(int i=0;i<fullName.length();i++) {
//         System.out.println(fullName.charAt(i));
//		}
		
		
		//compare
//		String string1="sarikaa";
//		String string2="sarika";
		
		
		//s1>s2:+ve value
		//s1==s2:0
		//s1<s2:-ve value
//		if(string1.compareTo(string2)==0) {
//			System.out.println("String are equal");
//			
//		}else {
//			System.out.println("strings are not equal");
//		}
		
		// using == 
//		if(string1==string2) {
//			System.out.println("String are equal");
//			
//		}else {
//			System.out.println("strings are not equal");
//		}
//		
		
		String sentence="My name is sarika";
		//substring(beg index,end index);
		String name=sentence.substring(7,sentence.length());
		String name2=sentence.substring(11);
		System.out.println(name);
		System.out.println(name2);
		
		
		//Strings are Immutable
	}

}
