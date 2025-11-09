package controlflow;


/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :11:51:55 am
  *Project :CoreJava
*/
public class Ternarydemo {

	public static void main(String[] args) {
int a=1100,b=220,max;
		
		System.out.println("First Number :"+a);
		System.out.println("Second Number :"+b);
		
		max=(a >b) ? a:b; // Ternary operator
		
		String msg=(a > b)?"A is Greatest":"B is Greatest";
		
		System.out.println("The Maximum of 2 nos is :"+max + " ."+msg);
	}
}
