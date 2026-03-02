import java.util.Scanner;

public class PerfectSquare23{
    public String PerfectSquare(int N){
        int sqrtN = (int)(Math.sqrt(N));
        if(sqrtN * sqrtN == N){
            return "Perfect Square";
        }
        return "Not A Perfect Square";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        PerfectSquare23 ob = new PerfectSquare23();
        int N = sc.nextInt();
        System.out.println(ob.PerfectSquare(N));
        sc.close();
    }
}