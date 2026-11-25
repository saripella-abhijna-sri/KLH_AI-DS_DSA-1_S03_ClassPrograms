//write a java program to find the sum and average of all array elements?
import java.util.Scanner;
public class Q2SumAvgArray {
   public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int a[] = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();
            sum = sum + a[i];
        }
        double avg =  sum / n;
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
    }
}