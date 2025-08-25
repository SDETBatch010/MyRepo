package javaPackage;

public class CallingInterfaceMethodsFromChildClass {

	public static void main(String[] args) {

		Animal an = new ChildClassforInterface();
		
		an.catSound();
		an.tigerSound();
		an.horseSound();
	}

}
