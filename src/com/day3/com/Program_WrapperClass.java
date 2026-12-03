package com.day3.com;

public class Program_WrapperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=10;
		
		Integer  data=10;
		
		//int------------->Integer: Autoboxing  primitive---->wrapper class
		
		//Integer-----------> unboxing wrapper class-----> primitive 
		
		char alpha='9';
		
		if(Character.isDigit(alpha))
			System.out.println("Digit");
		else {
			System.out.println("No Its not a Digit");
		}
		
		String str="123";
		
		int num1=Integer.parseInt(str);
		System.out.println("num1:"+ num1);
		num1++;
		System.out.println("num1:"+ num1);
		
		
		

	}

}
