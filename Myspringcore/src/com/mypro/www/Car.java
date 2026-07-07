package com.mypro.www;

public class Car {
	private Engine e;
	
	public Car(Engine e) {
		this.e=e;
	}
	public void feature() {
		e.ignite();
		e.applybreak();
	}

}
