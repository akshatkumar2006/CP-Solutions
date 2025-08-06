package Introductory;

import java.util.Arrays;
import java.util.Scanner;

public class MissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		for(int i = 0; i<n - 1; i++){
		    arr[i] = sc.nextInt();
		}
		
		
//		System.out.print(algo1(arr, n));
		System.out.print(algo2(arr, n));
		
		
		sc.close();
	}

	public static int algo2(int[] arr, int n) {
		// TODO Auto-generated method stub
		Arrays.sort(arr);
		
		int ans = 0;
		
		for(int i = 0; i<n - 1; i++) {
			if(arr[i] != arr[i + 1] - 1) {
				ans =  arr[i]+1;
				break;
			}
		}
		if(ans == 0) {
			ans = n;
		}
		return ans;
	}

	public static int algo1(int[] arr, int n) {
		// TODO Auto-generated method stub
		int xor = 1;
		int ans = 0;
		for(int i = 0; i<n - 1; i++){
		    int temp = xor^arr[i];
		    ans ^= temp;
		    xor++;
		}
		ans^=xor;
		return ans;
	}

}
