package miscellaneous;


/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :12:46:20 pm
  *Project :CoreJava
*/

public class VarArgs {
	
	public int sumNumber(int ... ar)
	{
		 System.out.println("argument length: " + ar.length);
	        int sum = 0;
	        for(int x: ar){
	            sum += x;
	        }
	        return sum;
	}

	public static void main(String[] args) {
		
        
  VarArgs ex= new VarArgs();
		
		int sum2 = ex.sumNumber(2, 4);
        System.out.println("sum2 = " + sum2);

        int sum3 = ex.sumNumber(1, 3, 5);
        System.out.println("sum3 = " + sum3);

        int sum4 = ex.sumNumber(1, 3, 5, 7);
        System.out.println("sum4 = " + sum4);
	}

}
