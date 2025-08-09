package com.dsa.level1.july21;

import java.util.ArrayList;
import java.util.List;

public class StayPositiveArray {

	public static void main(String[] args) {
		int [] arr = {-3,1,4,2};
		StayPositiveArray sp = new StayPositiveArray();
		int num = sp.getMinStartNumberToStayPositive(arr);
		System.out.println("num = " + num);
		int [] arr1 = {-6,-5,-4,-3,-2};
		num = sp.getMinStartNumberToStayPositive(arr1);
		System.out.println("num = " + num);
		int [] arr2 = {-3,2,4,-3,4};
		num = sp.getMinStartNumberToStayPositive(arr2);
		System.out.println("num = " + num);
	}

	private int getMinStartNumberToStayPositive(int [] arr) {
		List<Integer> stayPositiveList = new ArrayList<>();
		List<Integer> numberList = new ArrayList<>();
		int nextNumber;
		if(arr[0]<=0) {
			numberList.add(-arr[0]+1);//4
			stayPositiveList.add(1);//{1}
		} else {
			numberList.add(0);
			stayPositiveList.add(arr[0]);//
		}
		
		for(int i=1; i<arr.length; i++) {
			nextNumber = stayPositiveList.get(i-1) + arr[i];//1-2 = -1
			if(nextNumber<=0) {//-1
				numberList.add(- nextNumber+1); //
				stayPositiveList.add(1);
			} else {
				numberList.add(0);
				stayPositiveList.add(nextNumber);
			}
		}
		
		System.out.println(stayPositiveList);
		return numberList.stream().reduce(0, (a,b)->a+b);
	}
	
}
