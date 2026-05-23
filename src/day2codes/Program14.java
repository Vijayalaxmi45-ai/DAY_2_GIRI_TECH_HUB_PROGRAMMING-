package day2codes;

import java.util.Scanner;

public class Program14 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int angle1 = scan.nextInt();
		int angle2 = scan.nextInt();
		int angle3 = scan.nextInt();
		if((angle1==angle2)&& (angle2==angle3))
		{
			System.out.println("Equalateral Triangle");
		}
		else if(angle1==angle2 || angle2==angle3 || angle3==angle1)
		{
			System.out.println("Isocale Triangle");
		}
		else
		{
			System.out.println("Scalene Triangle");
		}
	}

}
