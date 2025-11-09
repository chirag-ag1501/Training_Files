package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :12:55:09 pm
  *Project :CoreJava
*/
public class CompositionDemo {

	public static void main(String[] args) {
		
	Honda hondaCity =new Honda();
	
	hondaCity.setColor("Silver"); //car class methods
	hondaCity.setMax_speed(180);	//car class methods
	
	System.out.println("*******Honda Car Details *********");
	System.out.println(hondaCity.getColor() +" Color");//car class methods
	System.out.println(hondaCity.getMax_speed()+" Speed");//car class methods
	
	hondaCity.hondaStart(); // honda class method-- > call ENgine class method
//	
//	hondaCity=null;
//	System.gc();
	System.out.println(hondaCity.getColor());
	
	Hyundai h =new Hyundai();
}


}
