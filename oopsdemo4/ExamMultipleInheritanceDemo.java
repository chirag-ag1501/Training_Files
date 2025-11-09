package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :11:06:18 am
  *Project :CoreJava
*/
public class ExamMultipleInheritanceDemo {

	public static void main(String[] args) {
	
		OnlineExam oe=new OnlineExam(122, "Vipul");
		OnlineExam oe2=new OnlineExam(133, "Kripa");
		
		oe.takeExam("Maths");
		oe2.takeExam("Physics");

		oe.displayResults();
		oe2.displayResults();
	}
}
