package com.dsa.level2.Aug9;

public class LongestPalindromeStr {
	
		public static void main(String [] args) {
			LongestPalindromeStr findPal = new LongestPalindromeStr();
			findPal.longestPalindrome("abb");
			System.out.println(findPal.longestPalindrome("madam"));
			System.out.println(findPal.longestPalindrome("aabbccd"));
			System.out.println(findPal.longestPalindrome("aabbccddcc"));
		}
	    public String longestPalindrome(String A) {
	    //If length of string is 1 or 0, return string itself
	      if(A.length()<=1)
	            return A;
	      System.out.println("input = " + A);
	      //convert string to char Array, so that accessing of indices will be easy
	      char[] charA = A.toCharArray();
	      int center;			//center index
	      int left, right;		//left and right index
	      int longestPalLength = 1;	//initialize longest palindrome length to 1
	      String longestPal = new String(A.substring(0,1));		//initalize longest palindrome to first letter
	      StringBuffer pal = new StringBuffer();				//initizlie pal variable to track current palindrome
	      
	      //run first for loop to track palindromes with odd center
	      //each char would be at center and then we will span across left and right sides to find longest palindrome
	      for(int i=0; i<charA.length; i++) {
	          center = i;
	          left = i-1;
	          right = i+1;
	          pal = new StringBuffer();
	          pal.append(charA[i]);
	         while(left>=0 && right<charA.length && charA[left]==charA[right]) {
	             pal.insert(0,charA[left]);
	             pal.append(charA[right]);
	             left--;
	             right++;

	         }
	         if(pal.length() > longestPalLength) {
	             longestPal = pal.toString();
	             longestPalLength = longestPal.length();
	             System.out.println("longest pal = " + longestPal);
	         }
	      }
	      
	      //run second for loop to track palindromes with 2 chars as center (even)
	      //set of 2 chars would be treated as center and its left and right side chars will be scanned
	        pal = new StringBuffer();
	      for(int i=0; i<charA.length-1; i++){
	         if(charA[i]==charA[i+1]){
	             left=i-1;
	             right = i+1+1;
	              pal = new StringBuffer();
	              pal.append(charA[i]);
	              pal.append(charA[i+1]);

	             while(left >=0 && right <charA.length && charA[left]==charA[right]) {
	                 pal.insert(0,charA[left]);
	                 pal.append(charA[right]);
	                left--;
	                 right++;
	             }
	         }
	         if(pal.length() > longestPalLength) {
	             longestPal = pal.toString();
	             longestPalLength = longestPal.length();
	             System.out.println("longest pal = " + longestPal);
	         }
	      }  
	        return longestPal;
	    }
}