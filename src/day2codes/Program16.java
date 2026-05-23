package day2codes;

import java.util.Scanner;

public class Program16 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int no = scan.nextInt();
		if(no==0)
		{
			System.out.println("Number is Zero!!!");
		}
		else if(no>0)
		{
			System.out.println("Number is Positive!!!");
		}
		else
		{
			System.out.println("Number is Negaive!!");
		}
	}

}
