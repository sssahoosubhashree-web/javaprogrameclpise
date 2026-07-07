package com.mypro.www;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Mama {
	public static void main(String[] args) {
		ApplicationContext Context=new ClassPathXmlApplicationContext("engine.xml");
		//Honda hn = Context.getBean("hn",Honda.classs);
		//Hundai ho = Context.getBean("ho",Hundai.class);
		//GM g = Context.GeatBean("g".GM.class);
		Car cr =Context.getBean("cr",Car.class);
		cr.feature();
	}

}
