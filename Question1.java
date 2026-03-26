package com.LevelOne;
import java.util.Scanner;
public class Question1 {
	//method
	public static String Checknumber(int n) {
		if(n>0) {
			return "positive";
		}else if(n<0) {
			return "negative";
		}else {
			return "zero";
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(Checknumber(n));
		sc.close();
	}

}
