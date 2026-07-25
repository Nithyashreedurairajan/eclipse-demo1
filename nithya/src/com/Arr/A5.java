package com.Arr;

import java.util.Arrays;

public class A5 {
	public static void main(String[] args) {
		int[] a = {1,2,2,1,13,1,1};
		System.out.println(Arrays.toString(a));
		int r = solve(a);
		System.out.println(r);
	}
	public static int solve(int[] a) {
		int sum = 0;
		boolean res= false;
		for(int i = 0;i<a.length;i++) {
			if(a[i]==13)
				res= false;
			else if(!res)
				sum+= a[i];
			
		}
		return sum;
	}
}
