//write a java program to find the smallest elemetnt in an array?
import java.util.Scanner;
public class Q4SmallestElement {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();
        }
        int smallest = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] < smallest) {
                smallest = a[i];
            }
        }
        System.out.println("Smallest  " + smallest);
    }
}