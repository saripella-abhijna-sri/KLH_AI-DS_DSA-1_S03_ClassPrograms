//write a java program to count the even and odd numbers in an array?
import java.util.Scanner;
public class Q5EvenOddCounter {
     public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int a[] = new int[n];
        int even = 0, odd = 0;
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();

            if (a[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}