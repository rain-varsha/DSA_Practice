package com.dsa.level1.july18;

public class PrimeCheck {

	public static void main(String[] args) throws Exception {
		PrimeCheck pc = new PrimeCheck();
		System.out.println("23 : "+pc.checkIfPrime(23));
		System.out.println("2 : " + pc.checkIfPrime(2));
		System.out.println("33 : " + pc.checkIfPrime(33));
		System.out.println("67 : " + pc.checkIfPrime(67));
	}
    public boolean checkIfPrime(int number) throws Exception {
        if(number<1 || number > 1000000001)
        	throw new Exception("Number not supported");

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
        if(factorsCount == 2)
        	return true;
        return false;    
    }

}
