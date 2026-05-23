package day2codes;

import java.util.Scanner;

public class Program18 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		double salary = scan.nextFloat();
		double hra = 0,da = 0,gross;
		if(salary<=10000)
		{
			hra = salary*0.20;
			da = salary*0.80;
		}
		else if(salary<=20000)
		{
			hra = salary*0.25;
			da = salary*0.90;
		}
		else if(salary>20000)
		{
			hra = salary*0.30;
			da = salary*0.95;
		}
		gross = salary+hra+da;
		System.out.println("Basic Salary :"+gross);
	}

}
