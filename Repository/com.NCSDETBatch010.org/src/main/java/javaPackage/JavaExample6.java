package javaPackage;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class JavaExample6 {

	public static void main(String[] args) {

		int[] a1 = new int[5];

		a1[0] = 8;
		a1[1] = 3;
		a1[2] = 1;
		a1[3] = 5;
		a1[4] = 7;
//		a1[5] = 9;


		
		
		//		
//		arr[0] = 8;
//		arr[1] = 5;
//		arr[2] = 9;
//		arr[3] = 2;	

		System.out.println(a1[0]);
		System.out.println(a1[1]);
		System.out.println(a1[2]);
		System.out.println(a1[3]);
		System.out.println(a1[4]);
//		System.out.println(a1[5]);
//		System.out.println(arr[6]);
//		System.out.println(a1[5]);
//		

		int[] j = { 8, 5, 9, 2, 7, 6, 8, 6, 3, 2 };

		System.out.println("Length is :" + j.length);

//		for (int i=0;i<(j.length);i++) {
//			System.out.println(j[i]);
//			
//		}
//		
		for (int arr : j) {

			System.out.println(arr);
		}

	}

}
