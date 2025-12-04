package com.nt.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import lombok.Data;

@Entity
@Data
public class Address {
	
	@Id
	private Integer addrId;
	private String city;
	private String state;
	private String type;
	
	@ManyToOne
	@JoinColumn(name = "emp_id")
	private Employee emp;

}
