package otherPackage;

import batSel1.JavaExample1Private;

public class CallingFromDiffrentPackforProtected extends JavaExample1Private {

	public static void main(String[] args) {
		
		CallingFromDiffrentPackforProtected je = new CallingFromDiffrentPackforProtected();
		System.out.println(je.a);
		je.method1();

	}

}
