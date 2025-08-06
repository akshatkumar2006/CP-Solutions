package Introductory;
import java.util.Scanner;
 
public class WeridAlgorithm {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(); // Using long to prevent integer overflow
        
        System.out.print(n); // Print initial number
        
        while (n != 1) {
            if (n % 2 == 0) {
                n /= 2;
            } else {
                n = n * 3 + 1;
            }
            System.out.print(" " + n); // Print each subsequent number
        }
        
        sc.close();
	}
 
}