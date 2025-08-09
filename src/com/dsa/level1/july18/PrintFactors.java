package com.dsa.level1.july18;

import java.util.List;
import java.util.ArrayList;

public class PrintFactors {

	public static void main(String[] args) {
		PrintFactors pf = new PrintFactors();
		System.out.println(pf.solve(100));
	}

    public List<Integer> solve(int number) {
        int factorsCount = 0;
        List<Integer> factors = new ArrayList<>();

    	if(number < 1 || number > 1000000001)
        	return factors;

        for(int i=1;i <= number;i++) {
        	if(number%i==0) {
        		if(number/i==i) {
        			factorsCount = factorsCount + 1;
        			factors.add(i);
        		} else {
        			factorsCount = factorsCount + 2;
        			factors.add(i);
        			factors.add(number/i);
        		}
        	}
        	if(number/i<=i)
        		break;
        }

        return factors.stream().sorted().toList();    
    }
}
