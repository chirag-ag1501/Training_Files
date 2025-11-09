package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :12:37:07 pm
  *Project :CoreJava
*/
public class RBI {
	//Final class: RBI rules cannot be inherited


	// Final variable (constant)


	// Final method (standard rule - cannot be overridden by banks)
      public static final double MIN_HL_RATE = 6.5;
      public final void showRBIGuidelines()
      {
    	  System.out.println("Min Home Loan Interest: "+MIN_HL_RATE);
      }

}
