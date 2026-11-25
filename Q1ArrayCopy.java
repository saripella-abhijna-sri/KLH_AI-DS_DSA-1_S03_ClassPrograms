//write a java program to copy one array element to another array?
import java.util.Scanner;
public class Q1ArrayCopy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] source = new int[n];
        System.out.println("Enter " + n + " elements:");
        for(int i = 0; i < n; i++) {
            source[i] = sc.nextInt();
        }
        int[] copy = new int[n];
        for(int i = 0; i < n; i++) {
            copy[i] = source[i];
        }
        System.out.println("Source array:");
        for(int i = 0; i < n; i++) {
            System.out.print(source[i] + " ");
        }
        System.out.println("\nCopied array:");
        for(int i = 0; i < n; i++) {
            System.out.print(copy[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}