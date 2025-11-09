package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :01-Nov-2025
 *Time :9:39:40 am
 *Project :CoreJava
 */
import java.util.*;
public class MultiplicationDEmo {

	public static void main(String[] args) {

		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();


		for (int i = 1; i <=n ; i++) {  
			for (int j = 1; j <=10 ; j++) { 

				System.out.println(i+" x "+j+" = "+i*j);
			}
			System.out.println(" ");
		}
sc.close();
	}

}
