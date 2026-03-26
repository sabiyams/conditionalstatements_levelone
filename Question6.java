package com.LevelOne;
import java.util.*;
public class Question6 {
	//method
	public static int CheckLargestNum(int a,int b) {
		if(a>b) {
			return a;
		}else {
			return b;
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(CheckLargestNum(a,b));
		sc.close();
	}
}
