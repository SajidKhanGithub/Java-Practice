package com.nt.demo;

import java.util.ArrayList;
import java.util.Iterator;

public class ExampleDemo {

	public static void main(String[] args) {
		ArrayList<String> arList=new ArrayList<String>();
		arList.add("Java");
		arList.add("is");
		arList.add("Powerful!!!");
		
		System.out.println(arList);
		//Retrieve elements from ArrayList using Iterator
		Iterator<String> iTer=arList.iterator();
		while(iTer.hasNext()){
		System.out.println(iTer.next());
		}

	}

}
