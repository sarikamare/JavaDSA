package com.java;

public class StringsReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		StringBuilder sb=new StringBuilder("hello");
//		
//		for(int i=0;i<sb.length()/2;i++) {
//			int front=i;
//			int back=sb.length()-1-i;//5-1-0=>4
//			
//			char frontChar=sb.charAt(front);
//			char backChar=sb.charAt(back);
//			
//			sb.setCharAt(front, backChar);
//			sb.setCharAt(back, frontChar);
//			
//			
//		}
//		
//		System.out.println(sb);
		
		//reverse method
		StringBuilder reversestrings=new StringBuilder("hello");
		
		reversestrings.reverse();
		
		System.out.println("Reversed string:"+reversestrings.toString());
	//	System.out.println(reversestrings);
		
		
		
		
		

	}

}
