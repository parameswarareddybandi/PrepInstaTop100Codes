import java.util.Scanner;
public class FibonacciSeries16 {
    public void FibonacciSeries(int N){
        int a = 0;
        int b = 1;
        for(int i=0;i<N;i++){
            System.out.print(a+" ");
            int temp = a;
            a = b;
            b = temp + b;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        FibonacciSeries16 ob = new FibonacciSeries16();
        ob.FibonacciSeries(N);
        sc.close();
    }
}