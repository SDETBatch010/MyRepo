package batSel1;

public class JavaExample1Private {
	public static void main(String[] args) {
	}	
	protected void method1() {
		System.out.println("Hello Protected");
	}
	protected int a = 10;
	protected String str = "SEDT";
}
class OutSideontheClass{
	public static void main(String[] args) {
		JavaExample1Private je = new JavaExample1Private();
	System.out.println(je.a);
	je.method1();
	}
	
}
