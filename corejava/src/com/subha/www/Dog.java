package com.subha.www;

import java.util.Iterator;

public class Dog {
	String name;
	String breed;
	String color;
	
	public void eat()
	{
		System.out.println("Dog is eating");
	}
	public void run()
	{
		System.out.println("Dog is running");
		
	}
public static void main(String[] args) {
	Dog d=new Dog();
		d.eat();
		d.run();
		
		for (int i = 0; i < args.length; i++) {
			System.out.println(args[i]); 
			
		}
		int x=0;
		while(x>3) {
			
		
		System.out.println("inside while loop");
		x++;
			
		}
}
}
		

