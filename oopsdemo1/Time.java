package oopsdemo1;


/**
  *Author :Chirag.Agarwal
  *Date :03-Nov-2025
  *Time :1:03:40 pm
  *Project :CoreJava
*/
//
//Java program to perform addition of 2 Times
//* t1 --> 12 : 45 :55 
//* t2 --> 10 : 30 :30
//*        23    16 :25
//* 
//* t1 + t2
//*   if sec> 60 .. mins should be incremented by 1 & sec -60,,
//*   if min> 60  ... hrs should be incremented by 1 & min -60

public class Time {
	
	 private int hrs, min, sec;
	 
	 Time(int hrs,int min,int sec){
		 this.hrs=hrs;
		 this.min=min;
		 this.sec=sec;
	 }
	 
	 void add(Time ob)
	 {
		this.hrs+=ob.hrs;
		this.min+=ob.min;
		this.sec+=ob.sec;
//		if(this.hrs>=24)
//		{
//			this.hrs=0;
//			this.min=0;
//			this.sec=0;
//		}
		

		if(this.sec>59)
		{
			this.sec-=60;
			this.min++;
		}
		
		if(this.min>59)
		{
			this.min-=60;
//			this.sec-=59;
			this.hrs++;
		}
	 }
void display()
{
	System.out.println(this.hrs+" : "+this.min+" : "+this.sec);
}
public static void main(String[] args) {
	Time t1=new Time(12,45,55);
	Time t2=new Time(10,30,30);
	t1.add(t2);
	t1.display();
}
}
