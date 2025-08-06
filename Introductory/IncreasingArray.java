package Introductory;

import java.util.Scanner;

public class IncreasingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		long[] arr = new long[n];
		
		for(int i = 0; i<n; i++) {
			arr[i] = sc.nextLong();
		}
		
		sc.close();
		
		long maxx = arr[0];
		long ans = 0;
		
		// 3 2 5 1 7
		for(int i =1; i<n; i++) {
			if(arr[i]<maxx) {
				maxx = Math.max(arr[i - 1], maxx);
				ans+=maxx - arr[i];
			}
		}
		
		System.out.println(ans);

	}

}
