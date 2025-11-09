package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :06-Nov-2025
  *Time :10:45:46 am
  *Project :CoreJava
*/
public class FoodMultipleInheritanceDemo {

	public static void main(String[] args) {
	FoodDeliverApp app=new FoodDeliverApp();
	
	app.takeOrder("Pizza");
	app.deliverPackage("D1233", "123 Main St, Cityville, NYC");
	app.orderSummary();
	app.serveFood();
	}
}
