package oopsdemo4;


/**
 *Author :Chirag.Agarwal
 *Date :06-Nov-2025
 *Time :10:57:55 am
 *Project :CoreJava
 */
public class OnlineExam extends GET implements Exam{

	private String subject;
	private int score;

	public OnlineExam(int rollNo, String name) {
		super(rollNo, name);
		this.subject = null;
		this.score = 0;
	}

	@Override
	public void takeExam(String subject) {
		this.subject = subject;
		System.out.println("Exam started for subject: " + subject);
		// Simulate exam scoring
		this.score = (int) (Math.random() * 100);
		System.out.println("Exam completed! Score: " + score + "/100");		
	}

	public void displayResults() {
		super.display();
		System.out.println("Subject: " + subject);
		System.out.println("Score  : " + score + "/100");
	}
}
