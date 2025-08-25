package javaPackage;

public class JavaExample7 {

	public static void main(String[] args) {

		int[][] arr2 = new int[3][4];
		int[][] arr3 = { { 7, 6, 9, 0 }, { 3, 6, 1, 3 }, { 9, 3, 25, 6 } };

//		int[][] arr = {{5,6,9}, {6,8,4}};

//		System.out.println("The number of arrays -"+arr.length);
//		System.out.println("The number of values in first array"+arr[0].length);
//		System.out.println("The number of values in Second array"+arr[1].length);

		int[][] arr1 = { { 9, 5, 2, 4, 8 }, { 2, 3, 8, 7, 9 }, { 1, 5, 3, 8 } };

		// for (int r = 0; r < arr1.length; r++) {
		for (int[] i : arr1) {

			for (int j : i) {
				System.out.print(j + " ");
			}
			System.out.println();

		}

//			for (int c = 0; c < arr1[r].length; c++) {
//
//				System.out.print(arr1[r][c]+"  ");
//
//			}
//			
//			System.out.println();
//
//		}

	}

}
