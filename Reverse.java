package com.gpt;

public class Reverse {

	int num; // default = 0

	public void display() {
		int rev = 0;
		int temp = num;

		while(temp != 0) {
			int rem = temp % 10;
			rev = rev * 10 + rem;
			temp = temp / 10;
		}

		System.out.println("Reverse Number = " + rev);
	}
}