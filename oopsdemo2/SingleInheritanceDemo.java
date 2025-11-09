package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :4:31:06 pm
  *Project :CoreJava
*/
public class SingleInheritanceDemo {

	public static void main(String[] args) {
		
		Developer jd=new Developer(222, "R J", "Spring");
		Developer dd=new Developer(444, "G K", "Hibernate");
		
		jd.display();
		jd.print();
		
		dd.display();
		dd.print();
		
	}

}
