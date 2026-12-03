package Task6;

import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer N (>= 2): ");
        int n = scanner.nextInt();

        for (int num = 2; num <= n; num++) {
            int divisors = 0;

            for (int d = 1; d <= num; d++) {
                if (num % d == 0) {
                    divisors++;
                }
            }

            if (divisors == 2) {
                System.out.print(num + " ");
            }
        }

        System.out.println();
        scanner.close();
    }
}
