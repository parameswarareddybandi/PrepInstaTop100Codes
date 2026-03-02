import java.util.Scanner;

public class HarshadNumber26 {
    public String HarshadNumber(int N){
        int orgN = N;
        int sum = 0;
        while(N > 0){
            int temp = N % 10;
            sum += temp;
            N = N/10;
        }
        if(orgN % sum == 0){
            return "Harshad Number";
        }
        return "Not A Harshad Number";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HarshadNumber26 ob = new HarshadNumber26();
        int N = sc.nextInt();
        System.out.println(ob.HarshadNumber(N));
        sc.close();
    }
}