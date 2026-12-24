package com.Payment;

public class ElectricityBillCalculation {
	
	void CalculateBill(int units) {
		int bill =0;
		
		if(units <= 100) {
			bill = units *2;
		} else if(units <= 200) {
			bill = 200 + (units - 100)* 3;
		} else if(units <= 500) {
			bill = 500 + (units - 100)* 5;
		} else {
			System.out.println("you used more than 500 units");
			return;
		}
		System.out.println("Total Electricy Bill = " + bill);
	}

}
