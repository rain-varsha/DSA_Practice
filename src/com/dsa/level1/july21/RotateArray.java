package com.dsa.level1.july21;

import java.util.ArrayList;

public class RotateArray {

	public static void main(String[] args) {

	}
	    public ArrayList<Integer> solve(ArrayList<Integer> numbers, int rotations) {
	        rotations = rotations % numbers.size();
	        ArrayList<Integer> numbersRotated  = new ArrayList<>();
	        int totalEle = numbers.size();
	        int j = 0;
	        //add numbers to front
	        for(j = 0; j<rotations; j++){
	            numbersRotated.add(numbers.get(totalEle-rotations+j));
	        }
	        //add numbers to end
	        for(int i=0; i<totalEle-rotations;i++,j++){
	            numbersRotated.add(j,numbers.get(i));
	        }
	        return numbersRotated;
	    }
	    
}
