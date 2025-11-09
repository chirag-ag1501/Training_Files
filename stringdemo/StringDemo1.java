package stringdemo;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :11:54:03 am
  *Project :CoreJava
*/
public class StringDemo1 {

	public static void main(String[] args) {
		//Program to create Strings using literals


		 // Compiler will check for the contents in string pool.
		        //If it exists new string is not created, It refers to the existing string
		        //If it does not exists a new String is created in String pool
		        String first="Java";
		        String second="Python";
		        String third="Programming";
		        String t=first+second;

		        System.out.println("The First String is : "+first);
		        System.out.println("The Second String is : "+second);

		        //String operations
		        System.out.println("The Length of Second String is : "+second.length());
		        System.out.println("The Joined String is : "+first.concat(third));
		        System.out.println(t);
		        System.out.println("The Comparison of first & Second String : "+first.equals(second));// returns boolean value

	}

}
