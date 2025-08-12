package com.Learning.designPatterns;

public class AbstractFactoryClass {
	Button button;
	Checkbox checkbox;
	
	
	
	
	
	
	public AbstractFactoryClass(Factoryaclass factoryaclass) {
		button=factoryaclass.createButton();
		checkbox=factoryaclass.createCheckBox();
	}
}




interface Factoryaclass{
	Button createButton();
	Checkbox createCheckBox();
	
}
class WindowsFactory implements Factoryaclass{

	@Override
	public Button createButton() {
		return new WindowButton();
		
	}

	@Override
	public Checkbox createCheckBox() {
		return new WindowCheckBox();
	}

	
}


class MacFactory implements Factoryaclass{

	@Override
	public Button createButton() {
		return new MacButton();
		
	}

	@Override
	public Checkbox createCheckBox() {
		return new MacCheckBox();
	}

	
}

interface Button{
	Button createButton();
}


interface Checkbox{
	Checkbox createCheckBox();
}


class WindowButton implements Button{
	
	 public WindowButton() {
		System.out.println("Window Button");
	}

	@Override
	public Button createButton() {
		
		return new WindowButton();
	}
	
}
class MacButton implements Button{
	
	 public MacButton() {
		System.out.println("Mac Button");
	}

	@Override
	public Button createButton() {
		
		return new MacButton();
	}
	
}

class WindowCheckBox implements Checkbox{
	
	 public WindowCheckBox() {
		System.out.println("Window CheckBox");
	}

	@Override
	public Checkbox createCheckBox() {
		return new WindowCheckBox();
	}

	
	
}
class MacCheckBox implements Checkbox{
	
	 public MacCheckBox() {
		System.out.println("Mac CheckBox");
	}

	@Override
	public Checkbox createCheckBox() {
		return new MacCheckBox();
	}

	
	
}




