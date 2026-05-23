package day2codes;

import java.util.Scanner;

public class Program7 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int no1 = scan.nextInt();
		int no2 = scan.nextInt();
		System.out.println("Before Swapping :"+no1+" "+no2);
		int temp = no1; 
		no1 = no2; 
		no2 = temp;
		System.out.println("After Swapping :"+no1+" "+no2);
	}

}
