package com.nt.model;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("pb")
@Data
@ConfigurationProperties(prefix = "info.per")
public class Person {

	/*
	 * @Value("${info.per.id}") private int id;
	 * 
	 * @Value("${info.per.name}") private String name;
	 */

	private int id;
	private String name;

	// HAS-A property
	private Address addrs;

	// array/List/Set properties
	private int marks[];
	private List<String> nickNames;
	private Set<Long> phoneNumbers;

	// Map properties
	private Map<String, Long> idCards;
	private Properties favFruits;

}
