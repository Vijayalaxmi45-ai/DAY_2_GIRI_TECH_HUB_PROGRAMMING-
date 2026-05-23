package day2codes;

import java.util.Scanner;

public class Program5 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter First Subject Marks ");
		int m1 = scan.nextInt();
		System.out.println("Enter second Subject Marks ");
		int m2 = scan.nextInt();
		System.out.println("Enter third Subject Marks ");
		int m3 = scan.nextInt();
		System.out.println("Enter fourth Subject Marks ");
		int m4 = scan.nextInt();
		System.out.println("Enter fifth Subject Marks ");
		int m5 = scan.nextInt();
		int total = m1+m2+m3+m4+m5;
		System.out.println("Total Marks :"+total);
		float percentage = total/5*100;
		System.out.println("Percentage :"+percentage);
	}

}
