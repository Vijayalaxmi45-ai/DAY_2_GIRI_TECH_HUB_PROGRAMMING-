package day2codes;

import java.util.Scanner;

public class Program4 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter angle 1");
		int angle1 = scan.nextInt();
		System.out.println("Enter angle 1");
		int angle2 = scan.nextInt();
		int sum = angle1+angle2;
		int angle3 = 0;
		if(angle1>0 && angle2>0 && sum<180)
		{
			 angle3 = 180-sum;
		}
		System.out.println(angle3);
	}

}
