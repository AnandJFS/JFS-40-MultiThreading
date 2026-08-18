package com.version4;
public class Consumer extends Thread{
	private CubbyHole cb;
	public Consumer(CubbyHole cb) {
		this.cb = cb;
	}
	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("Consumer got item "+i);
			int item = cb.get();
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
