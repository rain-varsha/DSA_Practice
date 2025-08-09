package com.dsa.level1.july21;

import java.util.ArrayList;
import java.util.List;
/**
 * Given an array A of N integers. 
 * Count the number of elements that have at least 1 elements greater than itself.
 */
public class CountSmaller {

		public static void main(String [] args) {
			CountSmaller cs = new CountSmaller();
			ArrayList<Integer> numbers = new ArrayList<>();
			numbers.add(1); numbers.add(2); numbers.add(3); numbers.add(4);
			System.out.println(cs.solve(numbers));
		}
	    public int solve(ArrayList<Integer> numbers) {

	        long count = 0; int totalEle = 0;
	        for(int i=0; i<numbers.size(); i++) {
	        	if(count>0){
                    count = 0;
                }
	        	for(int j=0; j<numbers.size(); j++) {
	        		
	        		if(numbers.get(j)>numbers.get(i)) {
	        			count++;
	        			break;
	        		}
	        	}
                if(count>0){
                    totalEle++;
                }
	        
	        }
	        return totalEle;
	    }

}
