package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :2:56:22 pm
  *Project :CoreJava
*/

class  Addition{

    public void add(){
        System.out.println("Method OverLoading demo");
    }
    public void add(int a,int b){
        System.out.println("The Addition of 2 Nos is : "+(a+b));
    }
    public void add(double a,double b){
        System.out.println("The Addition of 2  float Nos is : "+(a+b));
    }
    public void add(int a,int b,int c){
        System.out.println("The Addition of3 Nos is : "+(a+b+c));
    }
    public void add(String s1,String s2){
        System.out.println("The Addition of 2 Strings is : "+(s1+s2));
    }
}
public class OverloadDemo1 {

	public static void main(String[] args) {
	   Addition a=new Addition();
	   
	   a.add();
	   a.add(20,30.5f);
	   a.add(34.55f,530.50f);
	   a.add(100,300,600);
	   a.add("Java","Programming");
	}
}
