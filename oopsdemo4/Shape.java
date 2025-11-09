package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :4:34:44 pm
  *Project :CoreJava
*/
public interface Shape {
	
	 //implicitly public, static and final - constant
    public String LABEL="Shape";
     
    //interface methods are implicitly abstract and public
    void draw();
     
   public abstract double getArea();

}
