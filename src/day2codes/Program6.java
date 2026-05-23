package day2codes;

import java.util.Scanner;

public class Program6 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Principal :");
		int principal = scan.nextInt();
		System.out.println("Enter rate of Interest :");
		int rate = scan.nextInt();
		System.out.println("Enter Duration");
		float time = scan.nextFloat();
		float simpleInterest= (principal*rate*time)/100;
		System.out.println("Simple Interest :" + simpleInterest);
	}

}
