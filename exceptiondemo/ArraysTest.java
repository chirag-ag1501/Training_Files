package exceptiondemo;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :12:26:53 pm
  *Project :CoreJava
*/
public class ArraysTest {

	public static void main(String[] args) {

		String[] languages = {"C","C++","Java","Perl","Python"};

        try {
            for (int i = 0; i <=languages.length; i++) {
            System.out.println(languages[i]);
                }
            }
        catch (Exception e){
        	System.out.println(e.getMessage());
        	System.out.println(e.toString());
            e.printStackTrace();
        }
        finally {
            System.out.println("In Finally Block");
        }
        for (int i = 0; i <languages.length; i++) {
            System.out.println(languages[i]);
                }
	}

}
