package com.version3;
public class TicketBooking implements Runnable{
	private int available = 1;
	private int wanted;
	public TicketBooking(int wanted) {
		this.wanted = wanted;
	}
//	@Override
//	public synchronized void run() {
//		String name =  Thread.currentThread().getName();
//		if(wanted <= available) {
//			System.out.println("Ticket booked for "+name);
//			available = available - wanted;
//		}else {
//			System.out.println("Sorry no ticket for "+name);
//		}
//	}
	@Override
	public void run() {
		synchronized(this) {
			String name =  Thread.currentThread().getName();
			if(wanted <= available) {
				System.out.println("Ticket booked for "+name);
				available = available - wanted;
			}else {
				System.out.println("Sorry no ticket for "+name);
			}
		}
	}
}
