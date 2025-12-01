package javaclass;


public class Demo extends Object {

	public void m1() {
		m2();
		System.out.println("m1");
	}
	
	public void m2() {
		System.out.println("m2");
	}
	
	public static void main(String[] args) {
		Demo d = new Demo();
		d.m1();
	}
	 
	String s = "";
	
}
