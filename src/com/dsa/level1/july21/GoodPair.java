package com.dsa.level1.july21;

import java.util.ArrayList;
import java.util.List;

/**
 * Given an array A and an integer B. A pair(i, j) in the array is a good pair if i != j and (A[i] + A[j] == B). 
 * Check if any good pair exist or not.
 * 
 */
public class GoodPair {

	public static void main(String[] args) {
		GoodPair gp = new GoodPair();
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(1); numbers.add(2); numbers.add(3); numbers.add(4);
		gp.checkIfGoodPairExists(numbers, 4);
	}

    public int checkIfGoodPairExists(ArrayList<Integer> numbersList, int sum) {
        //Brute force
        for(int i=0; i<numbersList.size(); i++){
            for(int j=numbersList.size()-1;j>i;j--){
                if(numbersList.get(i) + numbersList.get(j) == sum) {
                    return 1;
                }
            }
        }
        return 0;
    }

}
