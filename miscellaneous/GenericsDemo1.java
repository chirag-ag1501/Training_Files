package miscellaneous;


/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :2:31:07 pm
 *Project :CoreJava
 */
public class GenericsDemo1 {
	public static void main(String[] args) {
	
		Sample<String> s1=new Sample<String>("Java");
		Sample<Integer> s2=new Sample<Integer>(12);
		Sample<Double> s3=new Sample<Double>(0.45);
		
		System.out.println("S1="+s1.getData());
		System.out.println("S2="+s2.getData());
		System.out.println("S3="+s3.getData());
		
	}
}
