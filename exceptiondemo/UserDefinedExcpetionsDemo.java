//package exceptiondemo;
//
//
///**
//  *Author :Chirag.Agarwal
//  *Date :07-Nov-2025
//  *Time :10:05:04 am
//  *Project :CoreJava
//*/
//public class UserDefinedExcpetionsDemo {
//
//	public static void main(String[] args) {
//		 CheckingAccount ck1=new CheckingAccount(101);
//
//	        System.out.println("Depositing 5000$ ...........");
//	        ck1.deposit(5000);
//
//	        try{
//	            System.out.println("Withdrawing 2000$.........");
//	            ck1.withdraw(2000);
//
//	            System.out.println("Withdrawing 5000$.........");
//	            ck1.withdraw(5000);
//	        }
//	        catch (InsufficientFundsException e){
//	            System.err.println("Sorry InSufficient Balance : "+ ck1.getBalance());
//	            e.printStackTrace();
//	        }
//
//	}
//
//}
