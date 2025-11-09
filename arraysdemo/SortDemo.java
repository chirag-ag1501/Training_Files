package arraysdemo;


/**
  *Author :Chirag.Agarwal
  *Date :01-Nov-2025
  *Time :11:11:12 am
  *Project :CoreJava
*/
import java.util.*;
public class SortDemo {

	public static void main(String[] args) {

		String[] lanaguages ={"Java","Ruby","Python","C++","Scala","Oak","C"};
        String[] lanaguages1 ={"Java","Ruby","Python","C++","Scala","Oak","C"};
        int[] numbers={34,12,5,66,23,1,89,2,100,45};
        int[] numbers1={34,12,5,66,23,1,89,2,100,45};


        System.out.println("Original Array : "+ Arrays.toString(lanaguages));
        Arrays.sort(lanaguages); //Inbuilt function of Arrays
        System.out.println("Sorted Array : "+ Arrays.toString(lanaguages));
        
        System.out.println("Original Array : "+ Arrays.toString(numbers));
        Arrays.sort(numbers); //Inbuilt function of Arrays
        System.out.println("Sorted Array : "+ Arrays.toString(numbers));

        //Partial Sort
        Arrays.sort(lanaguages1,2,lanaguages1.length);
        System.out.print("Array after Partial Sorting :");
        for(String x:lanaguages1){
            System.out.print(x+"\t");
        }
        System.out.println();
        Arrays.sort(numbers1,3, numbers.length);
        System.out.println("Array after Partial Sorting :"+ Arrays.toString(numbers1));
	
	}
}
