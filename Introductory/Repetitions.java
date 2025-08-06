package Introductory;

import java.util.*;
public class Repetitions{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		sc.close();
		
		int currLength = 1, maxLength = 1, i = 1;
		while(i<s.length()){
		    if(s.charAt(i) == s.charAt(i - 1)){
		        currLength++;
		    }else{
		        currLength = 1;
		    }
		    
		    maxLength = Math.max(maxLength, currLength);
		    
		    i++;
		}
		
		System.out.print(maxLength);
	}
}
