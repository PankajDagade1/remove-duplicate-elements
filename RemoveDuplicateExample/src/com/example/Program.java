package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Program {
	
	public static void main(String[] args) {
		
		String str = "dabcadefg";
		
		/*String ans = str.chars().distinct()
				.mapToObj(c -> String.valueOf((char)c))
				.collect(Collectors.joining());
		
		System.out.println(ans); */
		
		Arrays.stream(str.split(""))
		      .distinct()
		      .forEach(System.out::print);
		
//	  Map<Character, Long> countChar =	str.chars()
//		   .mapToObj(c -> (char) c)
//		   .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//	  
//	  
//	 List<Character> dupChar =  countChar.entrySet().stream()
//	                      .filter(entry -> entry.getValue() > 1)
//	                      .map(Map.Entry::getKey)
//	                      .collect(Collectors.toList());
//	  
//	  System.out.println("Duplicate character : "+dupChar);
		
	}

}
