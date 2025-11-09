package miscellaneous;


/**
 *Author :Chirag.Agarwal
 *Date :07-Nov-2025
 *Time :2:49:44 pm
 *Project :CoreJava
 */
public class GenericMethodsDemo1 {

		//Syntax: <type-parameter> return_type method_name (parameters) {...}

		public <T> void show(T a)
		{
			System.out.println("Generic Value is: "+a);
		}
		public <V,T> void hello(V a,T b)
		{
			System.out.println(a.getClass().getName()+" = "+a+" ");
			System.out.println(b.getClass().getName()+" = "+b+" ");
		}
		
		public static void main(String[] args) {
			GenericMethodsDemo1 gd=new GenericMethodsDemo1();
			
			
			gd.show(100);
			gd.show(1000.50);
			gd.show("Generics in Java");
			gd.show('A');
			gd.show(true);
			gd.show(10.0f);
			gd.show(10L);
			
			System.out.println();
			
			gd.hello(101, "James Gosling");
			gd.hello("Rod Jhonson","Spring");
			gd.hello("Java", 8);
			gd.hello(120, 200.50);
		}
}
