package com.programming;

public class ATM {
	private double viewBalance;
	private double depositAmount;
	private double withdrawAmount;
	
	public ATM(){
		
	}
	
	public double getviewBalance() {
		return viewBalance;
	}
	public void setBalanceAmount(double balance) {
		this.viewBalance = balance;
	}
	public  double getDepositAmount() {
		return depositAmount;
	}
	public void setDepositeAmount(double depositAmount) {
		this.depositAmount = depositAmount;
	}
	public double getWithdwawnAmount() {
		return withdrawAmount;
	}
}
