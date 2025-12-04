package com.nt.beans1;

import org.springframework.stereotype.Component;

@Component("bDart")
public class BlueDart implements Courier {
	
	public BlueDart() {
		System.out.println("BlueDart :: 0-param constructor");
	}

	@Override
	public String deliver(int oid) {
		return "Delivering (BlueDart) products having "+oid+ "order Id";
	}

}
