package com.gpt;

public class Fibonacci {

	int n; // default value = 0

	public void display() {
		int a = 0, b = 1;

		System.out.println("Fibonacci Series:");

		for(int i = 1; i <= n; i++) {
			System.out.print(a + " ");
			int c = a + b;
			a = b;
			b = c;
		}
	}
}