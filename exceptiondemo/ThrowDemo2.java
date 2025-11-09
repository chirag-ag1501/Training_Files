package exceptiondemo;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :12:52:57 pm
  *Project :CoreJava
*/
public class ThrowDemo2 {
	public static void checkEligibilty(int age,int weight){
        if(age < 12 || weight < 40)
            throw new ArithmeticException("Student is Not Eligible for Registration");
        else
            System.out.println("Student with Age :"+age+" and with Weight "+weight+" is Eligible");
    }
    
    
	public static void main(String[] args) {
   
	    System.out.println("********* Sports Eligibility Process ************");

	        checkEligibilty(20,45);
	        checkEligibilty(10,44);
	}

}
