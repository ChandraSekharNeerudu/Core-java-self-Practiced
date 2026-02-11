package interviewexample;

import java.util.Scanner;

public class sumof_even_odd {
	public int[] getsum(int N) {
		int even = 0;
		int odd = 0;
		int[] sum = new int[2];
		for (int i = 0; i <= N; i++) {
			if (i % 2 == 0) {
				even += i;
			} 
			else {
				odd += i;
			}
		}
		sum[0] = even;
		sum[1] = odd;

		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		sumof_even_odd obj = new sumof_even_odd();
		System.out.println("Enter a natural number ");
		int a = sc.nextInt();
		int[] b = obj.getsum(a);
		for (int j : b) {
			System.out.print(j + " ");
		}
	}
}
