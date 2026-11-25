//Write a java program to find factorial of a given number and find time complexity and space complexity of the program?
public class Q1Factorial { 
    public static void main(String[] args) {
        int num = 3;
        int factorial = 1;
        for(int i = 1; i <= num; i++) {
            factorial *= i;
        }
        System.out.println("factorial of number is " + factorial);
    }
}