package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :12:39:40 pm
  *Project :CoreJava
*/
public class AggregationBookDemo3 {
	
	public static void main(String[] args) {
		
		Author au=new Author("John",42,"USA");
		Publisher pb=new Publisher("Sun Publisher", "JDSR-III4", "LA");
		Book b=new Book("Java",800,au,pb);
		b.display();
		
	}

}
