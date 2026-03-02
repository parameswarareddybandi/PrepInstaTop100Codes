import java.util.Scanner;

public class PerfectNumber24 {
    public String PerfectNumber(int N){
        int sum = 0;
        for(int i = 1;i <= N/2;i++){
            if(N % i == 0){
                sum += i;
            }
        }
        if(sum == N){
            return "Perfect Number";
        }
        return "Not A Perfect Number";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        PerfectNumber24 ob = new PerfectNumber24();
        int N = sc.nextInt();
        System.out.println(ob.PerfectNumber(N));
        sc.close();
    }
}