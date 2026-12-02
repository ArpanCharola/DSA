// recursive approach - slowest
// Time Complexity: O(2^n)
//Space Complexity: O(n)
public class fib1{
    public static void main(String[] args){
        int n = 6;

        System.out.println(fibonacci(n));
    }
    private static long fibonacci(int n){
        if (n<=1) return n;
        return (fibonacci(n -1) + fibonacci(n-2));
    }
}