package com.version4;
public class Test {
	public static void main(String[] args) {
		
		CubbyHole cb = new CubbyHole();
		
		Producer p = new Producer(cb);
		Consumer c = new Consumer(cb);
		
		p.start();
		c.start();

	}
}
