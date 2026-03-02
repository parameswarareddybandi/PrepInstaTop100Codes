import java.util.Scanner;

public class StrongNumber22 {
    public String StrongNumber(int N){
        int[] fact = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
        int orgN = N;
        int sum = 0;
        while(N > 0){
            int temp = N % 10;
            //sum  += Factorial(temp); suitable for small numbers
            sum += fact[temp];
            N = N/10;
        }

        if(sum == orgN){
            return "Strong Number";
        }

        return "Not A Strong Number";
    }

    public int Factorial(int X){
        if(X == 1){
            return 1;
        }
        else return X * Factorial(X - 1);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        StrongNumber22 ob = new StrongNumber22();
        System.out.println(ob.StrongNumber(N));
        sc.close();
    }
}