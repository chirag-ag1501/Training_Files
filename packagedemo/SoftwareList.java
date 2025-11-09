package packagedemo;

import com.coforge.training.microsoft.OperatingSystem;
import com.coforge.training.oracle.Database;

/**
  *Author :Chirag.Agarwal
  *Date :07-Nov-2025
  *Time :10:34:39 am
  *Project :CoreJava
*/
public class SoftwareList {

	public static void main(String[] args) {
	
	//	OperatingSystem op=new OperatingSystem();
		Database d=new Database();
		System.out.println("***************List of OS****************");
		System.out.println("-----------------------------------------");
		System.out.println("List of DBs from oracle");
		d.printSoftware();
	}
}
