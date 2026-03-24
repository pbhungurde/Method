package com.gpt;

public class Demo2 {
	public void add(int a, int b) {
		int sum = a + b;
		System.out.println("Sum = " + sum);
	}

	public static void main(String[] args) {
		Demo2 d = new Demo2();
		d.add(10, 20);
	}

}
