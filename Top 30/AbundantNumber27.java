import java.util.Scanner;

public class AbundantNumber27 {
    public String AbundantNumber(int N){
        int sum = 0;
        for(int i = 1;i <= N/2;i++){
            if(N % i == 0){
                sum += i;
            }
        }
        if(sum > N){
            return "Abundant Number";
        }
        return "Not An Abundant Number";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        AbundantNumber27 ob = new AbundantNumber27();
        int N = sc.nextInt();
        System.out.println(ob.AbundantNumber(N));
        sc.close();
    }
}