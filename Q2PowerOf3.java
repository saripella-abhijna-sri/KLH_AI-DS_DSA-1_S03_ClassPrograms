//write a java program to find the power of 3.
import java.util.Scanner;
public class Q2PowerOf3 {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int number = 3;
        System.out.print("enter a power for the number: ");
        int powerOfNumber = scn.nextInt();
        int result = 1;
        for(int i = 0; i < powerOfNumber; i++) {
            result *= number;
        }
        System.out.println("Result="+ result);
    }
}