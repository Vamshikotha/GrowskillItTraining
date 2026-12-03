package com.day3.com;

public class Program_ReverseOfAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "hello i am good";
		String reverse= " ";
		
		for(int i=str.length()-1;i>=0 ;i--) {
			
			reverse= reverse+str.charAt(i);
			
		}
		System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reverse);
		
		
		

	}

}
