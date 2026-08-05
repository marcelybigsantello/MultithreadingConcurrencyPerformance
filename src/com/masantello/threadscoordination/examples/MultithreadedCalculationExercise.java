package com.masantello.threadscoordination.examples;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class MultithreadedCalculationExercise {

	public BigInteger calculateResult(BigInteger base1, BigInteger power1, BigInteger base2, BigInteger power2) {
        BigInteger result = BigInteger.ZERO;
        /*
            Calculate result = ( base1 ^ power1 ) + (base2 ^ power2).
            Where each calculation in (..) is calculated on a different thread
        */
        
        List<PowerCalculatingThread> powerCalculatingThreads = new ArrayList<>();
        
        powerCalculatingThreads.add(new PowerCalculatingThread(base1, power1));
        powerCalculatingThreads.add(new PowerCalculatingThread(base2, power2));
        
        for (Thread threads : powerCalculatingThreads) {
            threads.setDaemon(true);
            threads.start();
        }
        
        for (Thread thread : powerCalculatingThreads) {
            try {
				thread.join(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        }
        
     
        for (int i = 0; i < powerCalculatingThreads.size(); i++) {
        	result.add(powerCalculatingThreads.get(i).getResult());
        }
       
        return result;
    }

	public static class PowerCalculatingThread extends Thread {

		private BigInteger result = BigInteger.ONE;
		private BigInteger base;
		private BigInteger power;

		public PowerCalculatingThread(BigInteger base, BigInteger power) {
			this.base = base;
			this.power = power;
		}

		@Override
		public void run() {
			this.result = calculatePowerOperation(base, power);
		}

		private BigInteger calculatePowerOperation(BigInteger base, BigInteger power) {
			double powerOperation = Math.pow(base.doubleValue(), power.doubleValue());
			return BigDecimal.valueOf(powerOperation).toBigInteger();
		}

		public BigInteger getResult() {
			return result;
		}

	}

}
