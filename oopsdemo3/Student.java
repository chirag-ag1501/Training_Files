package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :12:08:48 pm
  *Project :CoreJava
*/
public class Student {

	 private int rollNo;
	    private String name;
	    private static String college="UPES"; //static Variable
	 
	    
	     public Student(int rollNo, String name) {
			this.rollNo = rollNo;
			this.name = name;
		}
		 public static void collegeChange(){ //static Method
	        college="VTU";
	    }
	    public void display(){
	        System.out.println(this.rollNo+" "+this.name+" "+college);
	    }
	
}
