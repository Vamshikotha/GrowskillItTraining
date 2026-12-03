package com.day3.com;

interface IUserA{
	void hello();
}

interface IUserB{
	void bye();
	void hello();
}

Class UserC implements IUserA, IUserB 
			{
	public void hello() {
		System.out.println("hello");
	}
	
	public void bye() {
		System.out.println("bye");
	}
	
}
public class Program_MultipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
