package com.masantello.threadscreation.examples;

public class ThreadsCreationWithException_Example01 {
	
	
	public static void main(String[] args) {
		Thread thread = new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				throw new RuntimeException("Intentional exception");
			}
		});
		
		thread.setName("Misbehaving Thread");
		
		thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
			
			@Override
			public void uncaughtException(Thread t, Throwable e) {
				System.out.println("A critical error happened in thread " + t.getName() 
				+ "\nThe error was: " + e.getMessage());
				
			}
		});
		thread.start();
	}

}
