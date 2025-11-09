package collectionsdemo;


/**
 *Author :Chirag.Agarwal
 *Date :08-Nov-2025
 *Time :11:59:44 am
 *Project :CoreJava
 */
public class Student implements Comparable<Student>{

	int rollno, age;
	String name;

	@Override
	public int compareTo(Student st) {
		if(age==st.age)
			return 0;
		else if(age>st.age)
			return 1;
		else return -1;
	}

	public Student(int rollno, String name, int age) {
		this.rollno = rollno;
		this.age = age;
		this.name = name;
	}	
}
