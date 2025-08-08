package com.tnsif.springcore2;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
	  public static void main(String[] args) {
		  //load the config file
	   ApplicationContext context=new ClassPathXmlApplicationContext("springconfig.xml");
	   //getBase
	   College college=context.getBean("college",College.class);
	   college.showCollegeDetails();
	  }
	}