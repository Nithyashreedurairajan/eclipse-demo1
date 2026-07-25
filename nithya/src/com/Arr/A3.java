package com.Arr;

import java.util.Arrays;

public class A3 {
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6};
		System.out.println(Arrays.toString(a));
		int res=solve(a);
		System.out.println(res);
		}
	public static int solve(int[] a) {
		int max=a[0],min=a[0],sum=0;
		for(int i=0;i<a.length;i++) {
			max=Math.max(max,a[i]);
			min=Math.min(min,a[i]);
			sum+=a[i];
			System.out.println("max"+max);
			System.out.println("min"+min);
			System.out.println(sum+"sum");
		}
		return (sum-max-min)/(a.length-2);
	}

}
