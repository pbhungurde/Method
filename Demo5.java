package com.gpt;

public class Demo5 {
  public int LargestNumber(int a, int b) {
	  if(a>b) {
		  return a;
	  }else {
		  return b;
	  }
  }
  public static void main(String[] args) {
	Demo5 d=new Demo5();
int result = d.LargestNumber(40,50);
	System.out.println("Largest Number is "+result);
}
}
