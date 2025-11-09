package controlflow;


/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :2:25:17 pm
  *Project :CoreJava
  *Java prog to find sum of +ve numbers
*/
import java.util.*;
public class SumPositive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int sum=0,number=0;
	        Scanner input =new Scanner(System.in);

	// Loop continues until entered number is Positive
	        while(number>=0){
	            sum +=number;
	            System.out.println("Enter a Number : ");
	            number=input.nextInt();
	        }
	        System.out.println("The Sum of Positive Nos is : "+sum);
	        input.close();
	}

}
