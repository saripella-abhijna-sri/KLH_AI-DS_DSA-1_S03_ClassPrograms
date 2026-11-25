//write a java program to search an element in the given array?
import java.util.Scanner;
public class Q6SearchArray {
      public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();
        }
        System.out.println("Enter element to search:");
        int number2 = scn.nextInt();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (a[i] == number) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("element found");
        } else {
            System.out.println("element not found");
        }
    }
}