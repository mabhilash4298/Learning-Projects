package com.Learning.designPatterns;

import java.util.Arrays;
import java.util.List;



public class MainClassRunner {

	public static void main(String[] args) {
		System.out.println("SingleTon");
		singleTonMethod();
		System.out.println("+++++++++++++++++++++++++");
		System.out.println("Factory");
		factoryMethod();
		System.out.println("++++++++++++++++++++");
		System.out.println("Builder");
		builderMethod();
		System.out.println("++++++++++++++++++++");
		System.out.println("abstractFactory");
		abstractFactory("Mac");
		System.out.println("++++++++++++++++++++");
		System.out.println("Startegy");
		strategyDesign(3000,200,400);
		System.out.println("++++++++++++++++++++");
		System.out.println("Startegy");
		observer();
		
		}

	public static void singleTonMethod(){
		SingleTonClass singleTonClass1=SingleTonClass.getInstance();
		System.out.println(singleTonClass1);
		SingleTonClass singleTonClass2=SingleTonClass.getInstance();
		System.out.println(singleTonClass2);
		System.out.println(singleTonClass2==singleTonClass1);

	}

	public static void factoryMethod(){
		FactoryClass factoryClass=new FactoryClass();
		factoryClass.factoryClass("cricle");

		Shape s=factoryClass.factoryClass("cricle");
		s.draw();
		System.out.println(factoryClass.factoryClass("triangle"));
	Shape s1=factoryClass.factoryClass("triangle");
	s1.draw();
		
	}

	
	public static void builderMethod(){

		BuilderCar c=new BuilderCar.Builder().setDoorNo(4).setName("BMW").setPaintColor("Blue").build();
		BuilderCar c1=new BuilderCar.Builder().setDoorNo(4).setName("BMW").setPaintColor("Blue").build();
	System.out.println(c);
	System.out.println(c1);
	}


public static void abstractFactory(String ostype) {
	
	
	Factoryaclass factoryaclass = null;
	
	if(ostype.equalsIgnoreCase("Window")) {
		factoryaclass=new WindowsFactory();
	}else if(ostype.equalsIgnoreCase("Mac")) {
		factoryaclass=new MacFactory();
	}else {
		 throw new IllegalArgumentException("Invalid OS type: " + ostype);
	}
	
	
	AbstractFactoryClass fac=new AbstractFactoryClass(factoryaclass);
	
}

public static void strategyDesign(int amount,int amount2,int amount3) {
	StategriesDesignContex stategriesDesignContex=new StategriesDesignContex();
	
	stategriesDesignContex.setPaymentStrategy(new CardPaymentStrategy());
	stategriesDesignContex.payAmount(amount);
	
	stategriesDesignContex.setPaymentStrategy(new UpiPaymentStrategy());
	stategriesDesignContex.payAmount(amount2);
	
	stategriesDesignContex.setPaymentStrategy(new CashPaymentStrategy());
	stategriesDesignContex.payAmount(amount3);
	
}

public static void observer() {
	 WeatherData weatherData = new WeatherData();

     Observer currentDisplay = new CurrentConditionsDisplay();
     Observer forecastDisplay = new ForecastDisplay();

     weatherData.registerObserver(currentDisplay);
     weatherData.registerObserver(forecastDisplay);

     weatherData.setMeasurements(30.5f, 65.0f, 1012.1f);
     weatherData.notifyObserver();
     weatherData.setMeasurements(28.3f, 70.0f, 1009.5f);
     weatherData.notifyObserver();
}

}



