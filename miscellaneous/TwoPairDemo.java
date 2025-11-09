package miscellaneous;

import java.util.Scanner;

/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :2:43:31 pm
 *Project :CoreJava
 */
public class TwoPairDemo {

	public static void main(String[] args) {

		Pair<String,Integer> p1=new Pair<String, Integer>("The Car Guys", 10);

		Scanner s=new Scanner(System.in);

		System.out.println("Our Current Rating for "+p1.getFirst() + " is : "+p1.getSecond());

		System.out.println("How would you rate them ?:");
		int score =s.nextInt();

		p1.setSecond(score);

		System.out.println("Our New Rating for "+p1.getFirst() + " is : "+p1.getSecond());

		Pair<String,Float> p2=new Pair<String,Float>("TROY",8.5f);


		System.out.println("Our Current Rating for "+p2.getFirst() + " is : "+p2.getSecond());

		System.out.println("How would you rate them ?:");
		float score1 =s.nextFloat();

		p2.setSecond(score1);

		System.out.println("Our New Rating for "+p2.getFirst() + " is : "+p2.getSecond());

		Pair<Integer,Float> p3=new Pair<Integer,Float>(3,8.5f);

		System.out.println("Our current Rating for "+p3.getFirst() + " is : "+p3.getSecond());
		System.out.println("How would you rate them ?:");
		float score3 =s.nextFloat();
		p3.setSecond(score3);
		System.out.println("Our New Rating for "+p3.getFirst() + " is : "+p3.getSecond());
		s.close();
	}

}
