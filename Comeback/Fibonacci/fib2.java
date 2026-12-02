//Iterative DP w space optimization 
// TC: O(n)
//SC: O(1)
public class fib2 {
    public static void main(String[] args) {
        int n = 7;

        System.out.println(fibonacci(n));
    }
    private static long fibonacci(int n){
        int a = 0;
        int b = 1;
        if (n <= 1) return n;

        for (int i =2; i <= n; i++){
            int temp = a + b;
            a = b;
            b = temp;
        }
        return b;
    }
}
