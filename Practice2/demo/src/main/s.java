package main;

import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;

public class s {

	// wap for print the those number from array contain the 8 number
	public static void main(String[] args) {

//		int[] numbers = { 18, 25, 83, 47, 588, 90, 8, 123, 89 };
//
//		for (int num : numbers) {
//
//			int temp = num;
//
//			while (temp > 0) {
//				if (temp % 10 == 8) {
//					System.out.print(num + " ");
//					break;
//				}
//				temp = temp / 10;
//				
//			}
//			
//		}
//		System.out.println();
//		System.out.println(LocalDateTime.now());

//		int[] arr = { 1, 4, 5 };
//		int n = 5;
//		ArrayList<Integer> al = new ArrayList<Integer>();
//		for (int a : arr) {
//			al.add(a);
//		}	
//		for( int i=1;i<n;i++) {
//			if(!al.contains(i)) {
//				System.out.println(i);
//			}
//		}
		int num[] = { 1, 354, 0, 0, 3, 4, 5, 7, 0, 8 };
		int index = 0;
		for (int i = 0; i < num.length; i++) {
			if (num[i] != 0) {
				num[index] = num[i];
				index++;
			}
		}
		while (index < num.length) {
			num[index] = 0;
			index++;
		}
		System.out.println("After moving zeros: " + Arrays.toString(num));

	}
}
