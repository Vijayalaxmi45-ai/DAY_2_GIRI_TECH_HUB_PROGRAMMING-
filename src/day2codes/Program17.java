package day2codes;

import java.util.Scanner;

public class Program17 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int no = scan.nextInt();
		if(no%5==0 && no%11==0)
		{
			System.out.println("Divisible by 5 & 11");
		}
		else
		{
			System.out.println("Not Divisible by 5 & 11");
		}
	}

}
