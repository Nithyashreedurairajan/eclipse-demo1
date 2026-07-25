package com.Arr;

import java.util.Arrays;

public class A7 {
	public static void main(String[] args) {
		int[] a= {1,2,3,2};
		System.out.println(Arrays.toString(a));
		System.out.println(solve(a));

	}
	public static boolean solve(int[] a) {
		for(int i=0;i<a.length-1;i++) {
			if(a[i]==a[i+1])
				return true;
		}
		return false;
	}

}
