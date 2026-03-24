package com.gpt;

public class PrimeNumber {

	int num;

	public void display() {
		boolean isPrimeNumber = true;

		if(num <= 1) {
			isPrimeNumber = false;
		} else {
			for(int i = 2; i <= num/2; i++) {
				if(num % i == 0) {
					isPrimeNumber = false;
					break;
				}
			}
		}

		if(isPrimeNumber)
			System.out.println("Prime Number");
		else
			System.out.println("Not Prime Number");
	}
}