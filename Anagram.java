package javaclass;

import java.util.Arrays;
import java.util.Scanner;
public class Anagram {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the word");
		String word = s.next();
		System.out.println("enter the 2nd word");
		String word1 = s.next();
		if(word.length() == word1.length()) {
			char[] ch1 = word.toLowerCase().toCharArray();
			char[] ch2 = word1.toLowerCase().toCharArray();
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			if(Arrays.equals(ch1, ch2)) {
				System.out.println("The given string is anagram");
			}else {
				System.out.println("The given string is not anagram");
			}
		}else {
			System.out.println("Not an anagram");
		}
		s.close();
	}
}
