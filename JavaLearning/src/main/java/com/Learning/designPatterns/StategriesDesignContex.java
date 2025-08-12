package com.Learning.designPatterns;

public class StategriesDesignContex {
	private PaymentStrategy paymentStrategy;
	
	public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
		this.paymentStrategy=paymentStrategy;
	}
	
	 public void payAmount(int amount) {
	        if (paymentStrategy == null) {
	            throw new IllegalStateException("Payment strategy not set");
	        }
	        paymentStrategy.payment(amount); 

}

}

interface PaymentStrategy {
	void payment(int amount);
	
}

class UpiPaymentStrategy implements PaymentStrategy{

	@Override
	public void payment(int amount) {
	System.out.println("Payment is Done through the UPI method "+amount);
		
	}
	
}

class CardPaymentStrategy implements PaymentStrategy {
	@Override
	public void payment(int amount) {
		System.out.println("Payment is Done through the CardPaymentStrategy method "+amount);
	}
}

class CashPaymentStrategy implements PaymentStrategy{
	@Override
	public void payment(int amount) {
		System.out.println("Payment is Done through the CashPaymentStrategy method "+amount);
	}
	
}



