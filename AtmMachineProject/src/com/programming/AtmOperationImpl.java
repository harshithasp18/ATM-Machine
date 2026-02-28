package com.programming;

import java.util.Map;
import java.util.HashMap;


public class AtmOperationImpl implements AtmOperationInterf{
	ATM atm=new ATM();
	Map<Double,String> ministmt=new HashMap<>();
	@Override
	public void viewBalance() {
		System.out.println("Available Balance is : "+ atm.getviewBalance());
		
	}

	@Override
	public void withdrawAmount(double withdrawAmount) {
		if(withdrawAmount%500==0) {
		    if(withdrawAmount<=atm.getviewBalance()) {
			ministmt.put(withdrawAmount," Amount Withdwawn");
			System.out.println("Collect the Cash " + withdrawAmount);
			atm.setBalanceAmount(atm.getviewBalance()-withdrawAmount);;
			viewBalance();
		}
		else {
			 System.out.println("Insufficient Balance");
		}
		}
		else {
			System.out.println("Please enter the amount in multipal of 500");
		}
	}

	@Override
	public void depositAmount(double depositAmount) {
		ministmt.put(depositAmount," Amount Deposited");
		System.out.println(depositAmount + "Deposited Successfully !!");
		atm.setBalanceAmount(atm.getviewBalance()+ depositAmount);
		viewBalance();
		
	}

	@Override
	public void viewMiniStatement() {
		for(Map.Entry<Double,String> m:ministmt.entrySet()) {
			System.out.println(m.getKey()+""+m.getValue());
		}
		
	}
	

}
