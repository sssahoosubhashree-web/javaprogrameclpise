package com.mypro.www;

public class Mobile{
	private Sim s;
	
	public Mobile(Sim s) {
		this.s=s;
	}
	public void feature() {
		System.out.println("the selected sim is "+s);
		s.calling();
		s.data();
	}
}