package com.LevelOne;
import java.util.*;
public class Question5 {
	//method
	public static String CheckLeapyear(int year) {
		if((year%4==0 && year%100!=0) || (year%400==0)) {
			return "leap year";
		}else {
			return "not a leap year";
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int year=sc.nextInt();
		System.out.println(CheckLeapyear(year));
		sc.close();
	}
}
