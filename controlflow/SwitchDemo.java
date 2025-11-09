package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :31-Oct-2025
 *Time :11:58:24 am
 *Project :CoreJava
 */
import java.util.*;
public class SwitchDemo {
	public static void main(String[] args) {
		
		int day;
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter day value (1-7) :");
		day=s.nextInt();
		
		switch(day) {
		case 1: System.out.println("It is Monday");
		break;
		case 2: System.out.println("It is Tuesday");
		break;
		case 3: System.out.println("It is Wednesday");
		break;
		case 4: System.out.println("It is Thursday");
		break;
		case 5: System.out.println("It is Friday");
		break;
		case 6: System.out.println("It is Saturday");
		break;
		case 7: System.out.println("It is Sunday");
		break;
		
		default:System.out.println("Enter a valid day");
		}
               s.close();   
	}
}
