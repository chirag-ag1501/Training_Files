package arraysdemo;


/**
  *Author :Chirag.Agarwal
  *Date :01-Nov-2025
  *Time :10:19:55 am
  *Project :CoreJava
*/
public class EnhancedforLoopDemo {

	public static void main(String[] args) {

		String[] names= {"Ron","James","Meera","Maya","Charles"};
		System.out.println("Using Enhanced for Loop");

		for(String name:names)
		{
			System.out.println(name);
		}
		System.out.println();
		System.out.println("Using Standard for Loop");
		for(int i=0;i<names.length;i++)
		{
			System.out.println(names[i]);
		}
		
	}

}
