package day2codes;

import java.util.Scanner;

public class Program12 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		char ch = scan.next().charAt(0);
		if(ch>=97 && ch<=122)
		{
			char capital = (char)(ch-32);
			System.out.println(capital);

		}
		else if(ch>=65 && ch<=90)
		{
			char small = (char)(ch+32);
			System.out.println(small);

		}
		else
		{
			System.out.println("Invalid");
		}
	}

}
