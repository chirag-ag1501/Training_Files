package oopsdemo4;


/**
 *Author :Chirag.Agarwal
 *Date :06-Nov-2025
 *Time :10:31:23 am
 *Project :CoreJava
 */
public class FoodDeliverApp implements Restaurant,DeliveryPartner{

	private String order;
	private String deliveryAddress,packageId;

//	public FoodDeliverApp(String order, String deliveryAddress) {
//		this.order = order;
//		this.deliveryAddress = deliveryAddress;
//	}

	@Override
	public void deliverPackage(String packageId, String destination) {
		this.packageId=packageId;
		this.deliveryAddress=destination;
		System.out.println("The Restaurant is delivering Package ID "+this.packageId+"to desination "+deliveryAddress);
	}

	@Override
	public void serveFood() {
		System.out.println("We also have excellent in-dine service....");
	}

	@Override
	public void takeOrder(String foodItem) {
		this.order=foodItem;
		System.out.println("Order recieved for :"+order);
	}

	 public void orderSummary() {
	        System.out.println("Order Summary:");
	        System.out.println("Package Id :"+packageId);
	        System.out.println("Food Item: " + order);
	        System.out.println("Delivery Address: " + deliveryAddress);
	    }

}
