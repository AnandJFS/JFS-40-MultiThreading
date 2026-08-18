package com.version3;
public class Test {
	public static void main(String[] args) {
		
		TicketBooking obj = new TicketBooking(1);
		
		Thread t1 = new Thread(obj, "Viral Vinu");
		Thread t2 = new Thread(obj, "Uppal Suji");
		Thread t3 = new Thread(obj, "Bapatla Prem");
		
		t1.start();
		t2.start();
		t3.start();
	}
}
