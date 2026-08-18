package com.version1;
public class Ttest {
	public static void main(String[] args) {
		MyThread obj = new MyThread();
		Thread t1 = new Thread(obj, "Viral Vinu");
		Thread t2 = new Thread(obj, "Bapatla Suji");
		Thread t3 = new Thread(obj, "Uppal Subha");
		
		t1.setPriority(Thread.MAX_PRIORITY);//10
		t2.setPriority(Thread.NORM_PRIORITY);//5
		t3.setPriority(Thread.MIN_PRIORITY);//1

		t1.start();
		t2.start();
		t3.start();
	}
}
