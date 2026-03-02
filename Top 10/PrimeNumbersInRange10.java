import java.util.ArrayList;
import java.util.Scanner;

public class PrimeNumbersInRange10 {
    public void PrimeNumbersInRange(int N1, int N2){
        
        ArrayList<Integer> primes = new ArrayList<Integer>();
        for(int i=N1;i<=N2;i++){
            int flag = 0;
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j == 0){
                    flag = 1;
                }
            }
            if(flag == 0){
                primes.add(i);
            }
        }
        System.out.println(primes);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrimeNumbersInRange10 ob = new PrimeNumbersInRange10();
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        ob.PrimeNumbersInRange(N1, N2);
        sc.close();
    }
}
