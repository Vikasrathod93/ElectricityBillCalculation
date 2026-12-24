package com.Payment;

import java.util.Scanner;

public class MainBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the units");
         int units = sc.nextInt();
         
         ElectricityBillCalculation Ebill = new ElectricityBillCalculation();
         Ebill.CalculateBill(units);
         sc.close();
       

	}

}
