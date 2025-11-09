package collectionsdemo;

import java.util.*;
/**
  *Author :Chirag.Agarwal
  *Date :08-Nov-2025
  *Time :12:05:27 pm
  *Project :CoreJava
*/
public class ComparableDemo {

	public static void main(String[] args) {
		
		ArrayList<Student> al=new ArrayList<Student>();
		al.add(new Student(111,"John",29));
		al.add(new Student(101,"Mike",19));
		al.add(new Student(121,"Lana",9));
		
		Collections.sort(al);
		for(Student st:al)
		{
			System.out.println(st.rollno+" "+st.name+" "+st.age );
		}
	}

}
