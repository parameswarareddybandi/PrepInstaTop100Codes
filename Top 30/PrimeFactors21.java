import java.util.Scanner;

public class PrimeFactors21 {
    public void PrimeFactors(int N){
        for(int i=2;i<=(int)(Math.sqrt(N));i++){
            if(isPrime(i)){
                while(N % i == 0){
                    System.out.print(i+" ");
                    N = N/i;
                }
            }
        }
        if(N > 1){
            System.out.print(N);
        }
    }

    public boolean isPrime(int X){
        for(int i=2;i<=(int)(Math.sqrt(X));i++){
            if(X % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        PrimeFactors21 ob = new PrimeFactors21();
        ob.PrimeFactors(N);
        sc.close();
    }
}