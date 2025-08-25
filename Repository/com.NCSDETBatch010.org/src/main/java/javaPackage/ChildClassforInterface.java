package javaPackage;

public class ChildClassforInterface implements Animal {
	@Override
	public void catSound() {
		System.out.println("Meow Meow");
	}
	@Override
	public void tigerSound() {
		System.out.println("Roar Roar");
	}
	@Override
	public void horseSound() {
		System.out.println("Horse Sound");
	}

}
