package com.LevelOne;
import java.util.*;
public class Question9 {
	//method
	public static String CheckVowCon(String ch) {
		char res=Character.toLowerCase(ch.charAt(0));
		if(res=='a' || res=='e' || res=='o' || res=='u' || res=='i') {
			return "vowel";
		}else {
			return "consonant";
		}
		//another approch
		/*ch=ch.toLowerCase();
		if(ch.equals("a') || ch.equals("e") || ch.equals("i") || ch.equals("u") || ch.equals("O")) {
			return "vowel";
		}else {
			return "consonant";
		}*/
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String ch=sc.next();
		System.out.println(CheckVowCon(ch));
		sc.close();
	}
}
