package controlflow;


/**
  *Author :Chirag.Agarwal
  *Date :31-Oct-2025
  *Time :3:02:41 pm
  *Project :CoreJava
*/
public class ForDemo {

	public static void main(String[] args) {

		int i,j;
		System.out.println("Displays numbers from 1 to 25");
		for(i=1;i<=25;i++)
		{
			System.out.println(i);
		}
		System.out.println();
		System.out.println("Displays numbers from 100 to 75");
		
		for(j=100;j>=75;j--)
		{
			System.out.println(j);
		}
		for(i=1,j=100;i<=25 && j>=75;j--,i++)
		{
			System.out.println(i+"\t" +j);
		}
		
	}

}
