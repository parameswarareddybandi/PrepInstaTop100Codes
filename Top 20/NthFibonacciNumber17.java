import java.util.Scanner;
public class NthFibonacciNumber17 {
    public int NthFibonacciNumber(int N){
        int a = 0;
        int b = 1;
        for(int i=0;i<N;i++){
            int temp = a;
            a = b;
            b = temp + b;
        }
        return b-a;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        NthFibonacciNumber17 ob = new NthFibonacciNumber17();
        System.out.println(ob.NthFibonacciNumber(N));
        sc.close();
    }
}