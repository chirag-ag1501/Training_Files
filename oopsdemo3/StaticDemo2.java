package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :12:10:55 pm
  *Project :CoreJava
*/
public class StaticDemo2 {

	public static void main(String[] args) {
		
		Student.collegeChange();

		Student s1=new Student(101,"Mike");
		Student s2=new Student(102,"John");
		Student s3=new Student(103,"Mary");
		s1.display();
		s2.display();
		s3.display();
	}

}
