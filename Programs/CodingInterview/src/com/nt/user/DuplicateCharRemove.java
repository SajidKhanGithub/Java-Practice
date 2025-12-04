package com.nt.user;

public class DuplicateCharRemove {

	public static void main(String[] args) {
		String str = "CloudTeCh";
		System.out.println(str.replaceAll("C", "")); //inbuilt method to replace char from the word
		
		char ch = 'C';
		removeChar(str, ch);

	}
	public static void removeChar(String str, char c) {
		String finalstr = "";
		
		for(int i = 0; i < str.length(); i++) {
			if(str.charAt(i) != c) {
				finalstr = finalstr + str.charAt(i);
			}
		}
		System.out.println(finalstr);
	}

}
