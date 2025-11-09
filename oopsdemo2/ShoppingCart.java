package oopsdemo2;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :4:45:29 pm
  *Project :CoreJava
*/
public class ShoppingCart extends Customer{

	 private String[] items;
	    private int itemCount;
	    
	    
	    public ShoppingCart(String name, String email) {
	    	    super(name, email);
			items = new String[10];
			itemCount = 0;
		}

		public void addItem(String item){
	        if(itemCount < items.length){
	            items[itemCount]=item;
	            itemCount++;
	            System.out.println(item+" Added to Cart");
	        }else {
	            System.out.println("Cart is Full. Cannot Add More Items.");
	        }
	    }

	    public void displayCart(){
	        System.out.println("Items in Cart: ");
	        for (int i = 0; i < itemCount; i++) {
	            System.out.println(items[i]);
	        }
	    }
	
}
