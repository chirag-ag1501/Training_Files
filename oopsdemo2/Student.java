package oopsdemo2;


/**
 *Author :Chirag.Agarwal
 *Date :04-Nov-2025
 *Time :11:51:39 am
 *Project :CoreJava
 */
public class Student {

	int rollNo;
	String name;

	Address ad; // Entity Reference -Aggregation - has a relationship

	public Student(int rollNo, String name, Address ad) {
		this.rollNo = rollNo;
		this.name = name;
		this.ad = ad;
	}

	void display()
	{
		System.out.println("---------- Student Details ------------");
		System.out.println("Student Id   :"+rollNo );
		System.out.println("Student Name :"+name);

		System.out.println("Address: "+ad.city+" "+ad.state+" "+ad.country+" "+
				ad.pincode);
	}

}
