//you are given an array of intergers(array name is nums) and an integer target return indexes of two numbers such that they add up to a target?
import java.util.Scanner;
public class Q3ArrayOfInteger {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scn.nextInt();
        int[] nums = new int[size];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {
                nums[i] = scn.nextInt();
            }
            System.out.print("Enter the target value: ");
            int target = scn.nextInt();
            int[] result = twoSum(nums, target);
            if (result != null) {
                System.out.println("Indexes of the two numbers that add up to the target: " + result[0] + ", " + result[1]);
            } else {
                System.out.println("No two numbers found that add up to the target.");
            }
        }
    }