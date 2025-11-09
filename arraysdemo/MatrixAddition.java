package arraysdemo;


/**
  *Author :Chirag.Agarwal
  *Date :01-Nov-2025
  *Time :11:46:18 am
  *Project :CoreJava
*/
import java.util.*;
public class MatrixAddition {

	public static void main(String[] args) {

		int[][] m1= {
				{1,2,3},
				{4,5,6}
		};
		int[][] m2= {
				{7,8,9},
				{10,11,12}
		};
		int r=m1.length;
		int c=m1[0].length;
		int [][] res=new int[r][c];
		
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
				res[i][j]=m1[i][j]+m2[i][j];
			}
		}
		
		for(int i=0;i<r;i++)
		{
			for(int j=0;j<c;j++)
			{
			System.out.print(res[i][j]+"\t");
			}
			System.out.println();
		}
		
	}

}
