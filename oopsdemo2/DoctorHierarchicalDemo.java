package oopsdemo2;


/**
 *Author :Chirag.Agarwal
 *Date :04-Nov-2025
 *Time :10:13:39 am
 *Project :CoreJava
 */
public class DoctorHierarchicalDemo {

	public static void main(String[] args) {

             Specialist sd=new Specialist(1001,"Mary", "Bengaluru", "Cardiologist");
             NonSpecialist nsd=new NonSpecialist(1011, "Gavin King", "Melbourne");
             
             sd.display();
             nsd.display();
	}

}
