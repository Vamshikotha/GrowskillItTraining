package com.day3.com;

 class Parent{
	String house;
	 static void print() {
		System.out.println("Parent");
	}
	
}

class Child extends Parent{
	String car;
	static void print() {
		System.out.println("Child");
	}
	
}

public class PolyMorphismProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Parent p = new Parent();
		
		p.print();
		
		Parent c= new Child();
		
		c.print();
		
		
		
		Child c2= new Child();
		c.print();

	}

}
