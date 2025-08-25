package sDETBatch010;

public class JavaExample1 {
	
	private void method1() {
		System.out.println("This is Private MEthod");
	}
	private int a = 10;
	private String str = "SDET";
	
	public static void main (String[] args) {
		JavaExample1 je = new JavaExample1();
		System.out.println(je.a);
		System.out.println(je.str);
		je.method1();
	}

}

class OutSideOnTheClass{
	
	public static void main (String[] args) {
		JavaExample1 je = new JavaExample1();
//		System.out.println(je.a);
//		System.out.println(je.str);
//		je.method1();
		
	}
}
