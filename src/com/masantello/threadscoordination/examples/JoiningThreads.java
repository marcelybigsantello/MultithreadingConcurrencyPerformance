package com.masantello.threadscoordination.examples;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JoiningThreads {

	public static void main(String[] args) throws InterruptedException {
		
		//What if the inputNumber is colossal? It's possible since these numbers can come from a file or an user's input
		List<Long> inputNumbers = Arrays.asList(1000000L, 3425L, 35465L, 123L, 23L, 777L);
		
		List<FactorialThread> threads = new ArrayList<>();
		
		for (long inputNumber : inputNumbers) {
			threads.add(new FactorialThread(inputNumber));
		}
		
		for (Thread thread : threads) {
			thread.setDaemon(true);
			thread.start();
		}
		
		//Forcing the Main thread to wait until all the factorial threads are finished. 
		//To prevent hardware resources' waste
		for (Thread thread : threads) {
			//Defensive programming
			//Take care of all edge scenarios --> passing a time's limit as an argument 
			//How long we are willing to wait for each of the worker threads 
			thread.join(2000); //It's always a good practice to add a tolerance as an argument of join() method
		}
		
		for (int i = 0; i < inputNumbers.size(); i++) {
			FactorialThread factorialThread = threads.get(i);
			
			if (factorialThread.isFinished()) {
				System.out.println("Factorial of " + inputNumbers.get(i) + " is: " + factorialThread.getResult());
			}
			else {
				System.out.println("The calculation for " + inputNumbers.get(i) + " is still in progress...");
			}
		}
		

	}
	
	public static class FactorialThread extends Thread {

		private long inputNumber;
		private BigInteger result = BigInteger.ZERO;
		private boolean isFinished = false;
		
		public FactorialThread(long inputNumber) {
			this.inputNumber = inputNumber;
		}
		
		@Override
		public void run() {
			this.result = factorial(inputNumber);
			this.isFinished = true;
		}

		private BigInteger factorial(long number) {
			BigInteger tempResult = BigInteger.ONE;
			
			for (long i = number; i > 0; i--) {
				tempResult = tempResult.multiply(new BigInteger(Long.toString(i)));
			}
			
			return tempResult;
		}
		
		public boolean isFinished() {
			return isFinished;
		}
		
		public BigInteger getResult() {
			return result;
		}
		
	}

}
