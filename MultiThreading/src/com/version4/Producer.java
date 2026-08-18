package com.version4;
public class Producer extends Thread{
	private CubbyHole cb;
	public Producer(CubbyHole cb) {
		this.cb = cb;
	}
	@Override
	public void run() {
		for (int i = 1; i <= 10; i++) {
			System.out.println("Producer insterted item "+i);
			cb.put(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
