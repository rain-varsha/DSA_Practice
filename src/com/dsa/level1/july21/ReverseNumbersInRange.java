package com.dsa.level1.july21;

import java.util.ArrayList;

/**
 * Given an array A of N integers and also given two integers B and C. 
 * Reverse the elements of the array A within the given inclusive range [B, C].
 */
public class ReverseNumbersInRange {
	public static void main(String [] args) {
		ReverseNumbersInRange rev = new ReverseNumbersInRange();
		ArrayList<Integer> list = new ArrayList<>();
		list.add(1); list.add(2); list.add(3); list.add(4); list.add(5); list.add(6);
		System.out.println(rev.reverse(list, 0, 3));
	}
    public ArrayList<Integer> reverse(ArrayList<Integer> numbers, int start, int end) {
        int temp;
        Integer [] swapped = new Integer[numbers.size()];
        for(int i=0; i<start; i++){
            swapped[i] = numbers.get(i);
        }
        for(int i = start, j=end; i < j; i++,j--) {
            //swap the elements at position i and j
            temp = numbers.get(i);
            swapped[i] =numbers.get(j);
            swapped[j]=temp;
        }
        for(int i = end + 1; i<numbers.size();i++){
            swapped[i] = numbers.get(i);
        }

        ArrayList<Integer>swappedNum = new ArrayList<>();
        for(int i=0; i<swapped.length; i++){
            swappedNum.add(swapped[i]);
        }
        return swappedNum;
    }
}
