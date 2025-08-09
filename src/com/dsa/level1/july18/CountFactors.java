package com.dsa.level1.july18;

public class CountFactors {

	public static void main(String[] args) {
		CountFactors cf = new CountFactors();
		System.out.println(cf.solve(100));
	}
	
    public int solve(int number) {
        if(number<1 || number > 1000000001)
        	return 0;

        int factorsCount = 0;
        for(int i=1;i<=number;i++) {
        	if(number%i==0) {
        		if(number/i==i) {
        			factorsCount = factorsCount + 1;
        		} else {
        			factorsCount = factorsCount + 2;
        		}
        	}
        	if(number/i<=i)
        		break;
        }

        return factorsCount;    
    }
}

