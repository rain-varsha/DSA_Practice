package com.dsa.level1.july21;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class SecondLargest {

	public static void main(String[] args) {
		SecondLargest.solve(List.of(1,2,3));
	}
    public static int solve(List<Integer> A) {
        Optional<Integer> optEle = A.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        if(optEle.isPresent())
        	return optEle.get();
        else
        	return -1;
    }

}
