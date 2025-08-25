package sDETBatch010;

public class ExceptionHandling4 {

	
		static double balance = 99.99;
		static double withDrawAmt = 100;
		public static void main(String[] args) {
			if(balance>=withDrawAmt) {
				System.out.println("Please take your Money");
			}
			else {
//				System.out.println("Insufficient Balance");
				throw new ArithmeticException("insufficient Balance please check your balance amt");
			}

		
	}

}
