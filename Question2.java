package com.LevelOne;
import java.util.*;
public class Question2 {
	//method
	public static String Checkevenodd(int num) {
		if(num%2==0) {
			return "even";
		}else {
			return "odd";
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		System.out.print(Checkevenodd(num));
		sc.close();
	}

}
