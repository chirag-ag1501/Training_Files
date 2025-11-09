package controlflow;


/**
 *Author :Chirag.Agarwal
 *Date :01-Nov-2025
 *Time :9:28:35 am
 *Project :CoreJava
 */
public class NestedLoopDemo {

	public static void main(String[] args) {

		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print("*\t");
			}
			System.out.println();
		}
	}

}
