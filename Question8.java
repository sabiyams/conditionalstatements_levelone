package com.LevelOne;
import java.util.*;
public class Question8 {
	//method
	public static String CheckTemp(int temp) {
		if(temp<=30) {
			return "Cold";
		}else if(temp>30 && temp<=55) {
			return "Warm";
		}else {
			return "Hot";
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int temp=sc.nextInt();
		System.out.println(CheckTemp(temp));
		sc.close();
	}
}
