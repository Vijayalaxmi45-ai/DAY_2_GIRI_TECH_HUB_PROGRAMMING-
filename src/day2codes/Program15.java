package day2codes;

import java.util.Scanner;

public class Program15 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
		int b = scan.nextInt();
		int c = scan.nextInt();
		if(b+c>a && a+c>b && a+b>c)
		{
			System.out.println("Valid Triangle!!!");
		}
		else
		{
			System.out.println("Not valid Triangle!!!");
		}
	}

}
