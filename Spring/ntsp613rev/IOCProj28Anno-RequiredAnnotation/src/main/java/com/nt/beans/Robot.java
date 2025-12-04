package com.nt.beans;

import org.springframework.beans.factory.annotation.Required;

public class Robot {
	private int id;
	private String name;
	private String category;
	private float weight;
	
	//generate setters & getters method
	
	@Required
	public void setId(int id) {
		this.id = id;
	}
	@Required
	public void setName(String name) {
		this.name = name;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public void setWeight(float weight) {
		this.weight = weight;
	}
	//generate toString()
	@Override
	public String toString() {
		return "Robot [id=" + id + ", name=" + name + ", category=" + category + ", weight=" + weight + "]";
	}
	

}
