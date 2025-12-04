package com.sajid.test;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Remove_Duplicate_Letter {

	public static void main(String[] args) {
			String str = "bcabc";
		
/*		//approach-1 using java8
		StringBuilder sb1 = new StringBuilder();
		str.chars().distinct().forEach(x -> sb1.append((char)x));
		System.out.println(sb1);
		
		//approach -2 using indexOf()
		
		StringBuilder sb2 = new StringBuilder();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			int idx = str.indexOf(ch, i+1); //checking element from 0th index to last index
			if(idx==-1) { //if the given character is not present in the string then the index position will return -1
				sb2.append(ch);
				
			}
		}
		System.out.println(sb2);
		
		//approach-3 using character array
		char[] arr = str.toCharArray();
		StringBuilder sb3 = new StringBuilder();
		for(int i=0;i<str.length();i++) {
			boolean repeated = false;
			//comparing that character from the remaining character whether it is repeated or not
			for(int j=i+1; j<arr.length;j++) {
				if(arr[i] == arr[j]) {
					repeated = true;
					break;
				}
			}
			if(!repeated) {
				sb3.append(arr[i]);
			}
		}
		System.out.println(sb3);
		
		//approach-4 using set interface method
		StringBuilder sb4 = new StringBuilder();
		Set<Character> set = new LinkedHashSet<>();
		for(int i=0; i<str.length(); i++) {
			set.add(str.charAt(i));
		}
		for(Character c:set) {
			sb4.append(c);
		}
		System.out.println(sb4);
	} */
	
	public String removeDuplicateLetters(String s)
	{
	    char[] c = s.toCharArray();
	    List<Character> list = new ArrayList<>();
	    for(char ch : c) 
	    {
	        list.add(ch);
	    }
	    
	    List<Character> newVal = list.stream().distinct().collect(Collectors.toList()); 
	    String newStr = "";
	    for(char ch : newVal) 
	    {
	        newStr += ch;
	    }
	    
	    return newStr;
	}
	

}
