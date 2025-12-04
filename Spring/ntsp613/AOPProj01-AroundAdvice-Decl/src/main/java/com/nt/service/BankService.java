package com.nt.service;

public class BankService {
	public double calcSimpleInterestAmount(double pAmt, double rate,double time) {
		System.out.println("BankService.calcSimpleInterestAmount()");
		return (pAmt * rate * time) / 100.0f;

	}

	public double calcCompoundInterestAmount(double pAmt, double rate,double time) {
		System.out.println("BankService.calcCompoundInterestAmount()");
		return (pAmt * Math.pow(1 + rate / 100, time)) - pAmt;
	}
}
