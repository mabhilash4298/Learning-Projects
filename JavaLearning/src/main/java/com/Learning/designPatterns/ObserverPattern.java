package com.Learning.designPatterns;

import java.util.ArrayList;
import java.util.List;

public class ObserverPattern {

}

interface Observer{
	void update(float temperature, float humidity, float pressure);
	
	}
interface Subject{
	void registerObserver(Observer o);
	void removeObserver(Observer o);
		void notifyObserver();
}


class WeatherData implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private float temperature;
    private float humidity;
    private float pressure;

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
//        notifyObserver();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }



	@Override
	public void notifyObserver() {
		for (Observer o : observers) {
            o.update(temperature, humidity, pressure);
        }
		
	}

} 
class CurrentConditionsDisplay implements Observer {
    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("Current Conditions: " + temperature + "°C, " + humidity + "% humidity");
    }
}

class ForecastDisplay implements Observer {
    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("Forecast: Pressure = " + pressure);
    }
}