package com.nt.demo;

import java.util.Arrays;
import java.util.List;
import java.util.Spliterator;

public class SpliteteratorDemo {
	public static void main(String[] args) {
		// Spliterator from an array

//		String[] languageArray = new String[] { "Java", "C", "C++", "Python", "Scala", "Kotlin" };
//		Spliterator<String> spliteratorOfArray = Arrays.spliterator(languageArray);

		List<String> languageList = Arrays.asList("Java", "C", "C++", "Python", "Scala", "Kotlin");
		Spliterator<String> languageSpliterator = languageList.spliterator();
		languageSpliterator.tryAdvance(System.out::println);
		languageSpliterator.tryAdvance(System.out::println);
	}

}
