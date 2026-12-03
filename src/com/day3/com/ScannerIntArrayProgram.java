package com.day3.com;

import java.util.Scanner;

public class ScannerIntArrayProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter size of array");
		
		int size= sc.nextInt();	
		
		int arr[]= new int[size];
		
		int sum =0;
		
		for(int i=0; i<size; i++) {
			System.out.println("enter element "+ (i+1));
			
			arr[i]= sc.nextInt();
			
			sum = sum+arr[i];
			
			}
		
		System.out.println("sum"+ sum);
		

	}

}
