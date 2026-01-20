package com.masantello.threadscreation.examples;

import java.util.ArrayList;
import java.util.List;

public class ThreadsCreation_Example01 {

	public static void main(String[] args) {
		
		Thread thread = new NewThread();
		
		Thread thread2 = new Thread();
		thread2.setName("Task 02");
		thread.start();
		
		Thread auditThread = new NewThread();
		auditThread.setPriority(Thread.MAX_PRIORITY);
		auditThread.setName("Audit Thread");
		auditThread.start();
		
		List<Runnable> tasks = new ArrayList<>();
		tasks.add(auditThread);
		
	}
	
	private static class NewThread extends Thread {
		@Override
		public void run() {
			//Code that executes on the new thread
			System.out.println("Hello from: " + this.getName());
		}
	}

}
