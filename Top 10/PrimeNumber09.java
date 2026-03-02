import java.util.Scanner;
public class PrimeNumber09 {
    public int PrimeOrNot(int N){
        for(int i=2;i<=Math.sqrt(N);i++){
            if(N%i == 0){
                return 0;
            }
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrimeNumber09 ob = new PrimeNumber09();
        int N = sc.nextInt();
        System.out.println(ob.PrimeOrNot(N));
        sc.close();
    }
}
