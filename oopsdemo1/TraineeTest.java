package oopsdemo1;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :3:08:15 pm
  *Project :CoreJava
*/
public class TraineeTest {

	public static void main(String[] args) {


Trainee t1=new Trainee(); // invokes implicit constructor
		t1.display();
		
		//invokes parameterized Constructor
		Trainee t2=new Trainee(222,"Rod Jhonson","Spring",7000);
		t2.display();
		
		Trainee t3=new Trainee(333, "Gavin King", "Hibernate", 6000);
		t3.display();
		
		Trainee t4=new Trainee(333, "Gavin King", "Hibernate", 6000);
		t4.display();
		
		if(t3.equals(t4)) {
			System.out.println("Objects t3 and t4 are Equal");
		}else {
			System.out.println("Objects t3 and t4 are Not Equal");
		}
	}

}
