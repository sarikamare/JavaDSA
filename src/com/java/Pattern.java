package com.java;

public class Pattern {
	public static void main(String[]args) {
		// pattern using println
//		System.out.println("*");	
//		System.out.println("**");	
//		System.out.println("***");	
//		System.out.println("****");
//     pattern using loops
		//Print Rectangular pattern
	 //int n=4;
    //int m=5;
//		for(int i=1;i<=4;i++) {
//			for(int j=1;j<=5;j++) {
//			System.out.print("*");
//			}
//			System.out.println();
//		
// print Hollow Rectangular
//Outer loop
//	for(int i=1;i<=n;i++) {
//		//Inner loop
//		for(int j=1;j<=m;j++) {
//			//cell->(i,j);
//			if(i==1 || j==1 || i==n || j==m) {
//			System.out.print("*");	
//		}
//			else {
//				System.out.print(" ");
//			}
//		}
//		System.out.println();
    
	//}
		// Half Pyramid
//		int n=4;
//		for(int i=1;i<=n;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//	}
		//Revert half Pyramid
//		int n=4;
//		for(int i=n;i>=1;i--) {
//			for(int j=1;j<=i;j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		//Revert half Pyramid(180 degree)
		int n=4;
		//outer loop
		for(int i=1;i<=n;i++) {
			//inner loop
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		
		}
	

}
