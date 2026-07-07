package com.mypro.www;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Customer {

	public static void main(String[] args) {

//				Sim sim=new Airtel();
//				sim.calling();
//				sim.data();
//				
//				sim=new Vodaphone();
//				sim.calling();
//				sim.data();

		ApplicationContext ac = new ClassPathXmlApplicationContext("Sims.xml");
//				Airtel air=(Airtel) ac.getBean("air");
		Airtel air = ac.getBean("air", Airtel.class);
//				air.calling();
//				air.data();
		Vodaphone vd = (Vodaphone) ac.getBean("vd");
//				Vodaphone vd=context.getBean("vd",Vodaphone.class);
//			   vd.calling();
//			    vd.data();
		System.out.println();
		Mobile mob = ac.getBean("m", Mobile.class);
		mob.feature();

		/*
		 * Airtel air =new Airtel(); air.calling(); air.data();
		 */
	}

}
