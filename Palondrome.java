package com.gpt;

public class Palondrome {
	

		int num;

		public void display() {
			int temp = num;
			int rev = 0;

			while(temp != 0) {
				int rem = temp % 10;
				rev = rev * 10 + rem;
				temp = temp / 10;
			}

			if(num == rev)
				System.out.println("Palindrome Number");
			else
				System.out.println("Not Palindrome");
		}
	}


