package com.LevelOne;
import java.util.*;
public class Question3and4 {

	//method
	public static String Checkdivisible(int n) {
		if(n%5==0 && n%3==0) {
			return "yes";
		}else {
			return "no";
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(Checkdivisible(n));
		sc.close();
	}
}
