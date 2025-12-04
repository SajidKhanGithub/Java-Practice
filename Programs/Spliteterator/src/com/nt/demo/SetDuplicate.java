package com.nt.demo;

import java.util.HashSet;
import java.util.Set;

public class SetDuplicate {
	int id;
	String name;

	public SetDuplicate(int id, String name) {
		this.id = id;
		this.name = name;
	}
	

	@Override
	public String toString() {
		return "SetDuplicate [id=" + id + ", name=" + name + "]";
	}


	public static void main(String[] args) {
		Set<SetDuplicate> s = new HashSet<>();
		s.add(new SetDuplicate(10, "aa"));
		s.add(new SetDuplicate(10, "aa"));
		System.out.println(s);
	}

}
