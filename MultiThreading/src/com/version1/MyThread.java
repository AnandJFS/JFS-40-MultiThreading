package com.version1;
public class MyThread implements Runnable{
	@Override
	public void run() {
		Thread t = Thread.currentThread(); //id, name, priority, group name
		System.out.println(t);
	}
}
