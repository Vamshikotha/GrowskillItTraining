package com.day3.com;

public class Prgoram_LengthOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "Hello i am good";
		
		System.out.println(str.split(" ").length);
		
		int space= 0;
		
		for(int i=0; i<=str.length()-1; i++) {
			
			if(str.charAt(i)==' ') {
				
				space++;
				
			}
		}
		
		System.out.println(space+1);
			

	}

}
