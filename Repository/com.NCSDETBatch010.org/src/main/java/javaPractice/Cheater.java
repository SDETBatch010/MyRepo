package javaPractice;

public class Cheater {

	public static void main(String[] args) {

		Student std = new Student();
		int no = std.getRollNo();
		String name = std.getStdName();
		long mob = std.getContactNo();
		System.out.println(no);
		System.out.println(name);
		System.out.println(mob);
		std.setRollNo(007);
		std.setContactNo(9885676546l);
		std.setStdName("Simran");
	}

}
