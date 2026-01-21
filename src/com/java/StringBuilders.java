package com.java;

public class StringBuilders {

	public static void main(String[] args) {
		StringBuilder sb= new StringBuilder("Sarika");
		System.out.println(sb);
		
		//char at index 0
		System.out.println(sb.charAt(0));
		
		//set char at index 0
		sb.setCharAt(0,'S');
		System.out.println(sb);
		
		//insert char
		sb.insert(0,'M');
		System.out.println(sb);
		
		//delete char/String 
		sb.delete(0,1);
		System.out.println(sb);
		
		//Append
		sb.append("m");
		sb.append("a");
		sb.append("r");
		sb.append("e");
		System.out.println(sb);
		
		
		//String Length
		System.out.println(sb.length());
		
		
		
		
		
		
	}

}
