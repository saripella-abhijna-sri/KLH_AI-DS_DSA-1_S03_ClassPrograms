//Write a java program to print Fibonacci series upto the specified no.of terms
public class Q3FibonacciSeries {
    public static void main(String[] args) {
        int n=5;
        int firstTerm=0;
        int secondTerm=1;
        System.out.println("fibonacci series upto:" + n);
       for(int i = 1; i<=n;i++) {
        System.out.print(firstTerm + " ");
        int nextTerm = firstTerm + secondTerm;
        firstTerm = secondTerm;
      secondTerm = nextTerm;
       }
    }
}