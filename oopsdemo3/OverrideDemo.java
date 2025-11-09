package oopsdemo3;


/**
  *Author :Chirag.Agarwal
  *Date :04-Nov-2025
  *Time :3:59:40 pm
  *Project :CoreJava
*/

class Bank{
	
	private String name;

    Bank(String name){
        this.name=name;
    }
    
    int getRateOfInterest(){
        return 0;
    }
    void display(){
        System.out.println("Welcome to "+name+" Bank");
    }	
}

public class OverrideDemo {
	
	public static void main(String[] args) {
		SBI b=new SBI("SBI");
		
	}

}

class SBI extends Bank{

	public SBI(String name) {
		super(name);
	}

	@Override
	int getRateOfInterest() {
		return super.getRateOfInterest();
	}
	
	
	
}
