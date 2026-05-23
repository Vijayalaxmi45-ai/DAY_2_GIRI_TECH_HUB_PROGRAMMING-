package day2codes;

import java.util.Scanner;

public class Program11 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int no = scan.nextInt();
		int squere = no*no;
		int sum =0;
		while(no>0)
		{
			no = no/10;
			sum = sum+no;
		}
		if(sum==no)
		{
			System.out.println("Neon Number");
		}
		else
		{
			System.out.println("Not Neon Number");
		}
	}

}
