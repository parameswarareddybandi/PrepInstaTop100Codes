import java.util.Scanner;

public class FactorsOfANumber20 {
    public void FactorsOfANumber(int N){
        for(int i=1;i<=N/2;i++){
            if(N % i == 0){
                System.out.print(i+" ");
            }
        }
        System.out.print(N);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        FactorsOfANumber20 ob = new FactorsOfANumber20();
        ob.FactorsOfANumber(N);
        sc.close();
    }
}