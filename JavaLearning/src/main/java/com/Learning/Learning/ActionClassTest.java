package com.Learning.Learning;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import static java.awt.event.ActionEvent.ACTION_FIRST;

public class ActionClassTest implements ActionListener {
	private Component container;
	
	public ActionClassTest(Component e) {
		this.container=e;
	}
	

	public static void main(String[] args) {
		Frame frame=new Frame();
		Component button=new Button();
		ActionClassTest ac=new ActionClassTest(button);


		button.setBackground(Color.RED);
		button.setName("Red Button");
		button.setVisible(true);
		button.setSize(20,10);
		frame.add(button);
		frame.validate();
		frame.pack();

		ac.actionPerformed(new ActionEvent(frame, ActionEvent.ACTION_PERFORMED	,"RED"));

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		String color=e.getActionCommand();
		if(color.equalsIgnoreCase("RED")) {
			container.setBackground(Color.RED);
			System.out.println(container);
				
				
				
		}
		
		
	}

}
