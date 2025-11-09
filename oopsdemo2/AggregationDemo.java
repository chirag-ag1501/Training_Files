package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :11:54:14 am
  *Project :CoreJava
*/
public class AggregationDemo {

	public static void main(String[] args) {
		
		Address ad1=new Address("Bengaluru","Karnataka","India",566016);
		Address ad2=new Address("Prague","Austin","Czech Republic",77777);
		
		Student s1=new Student(101, "Ravi", ad1);
		Student s2=new Student(102, "Avi", ad2);

		s1.display();
		s2.display();
	}

}
