//write a java program to reverse a given number and find the time and space complexity of the program?
public class Q4ReverTheNumber {
    public static void main(String[] args) {
        int num = 123456 ;
        int reversedNum = 0;
        while (num != 0) {
            int digit = num % 10;
            reversedNum = reversedNum * 10 + digit;
            num /= 10;
        }
        System.out.println("reversed number of the given number is:" + reversedNum);
    }
}