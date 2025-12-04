package com.nt.user;

public class Patient {
	private String name;
	private int age;
	private String diseaseName;
	private int billAmount;
	
	//default constructor
	public Patient() {
		
	}
	//parameterized constructor
	public Patient(String name, int age, String diseaseName, int billAmount) {
		super();
		this.name = name;
		this.age = age;
		this.diseaseName = diseaseName;
		this.billAmount = billAmount;
	}
	//generate getters & setters
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getDiseaseName() {
		return diseaseName;
	}
	public void setDiseaseName(String diseaseName) {
		this.diseaseName = diseaseName;
	}
	public int getBillAmount() {
		return billAmount;
	}
	public void setBillAmount(int billAmount) {
		this.billAmount = billAmount;
	}
	//generate toString()
	@Override
	public String toString() {
		return "Patient [name=" + name + ", age=" + age + ", diseaseName=" + diseaseName + ", billAmount=" + billAmount
				+ "]";
	}
	

}
