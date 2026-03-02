import java.util.Scanner;

public class AutomorphicNumber25 {
    public String AutomorphicNumber(int N){
        int Square = N * N;
        int len = String.valueOf(N).length();
        int lastDigits = Square%(int)(Math.pow(10, len));
        if(N == lastDigits){
            return "Automorphic Number";
        }
        return "Not A Automorphic Number";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        AutomorphicNumber25 ob = new AutomorphicNumber25();
        int N  = sc.nextInt();
        System.out.println(ob.AutomorphicNumber(N));
        sc.close();
    }
}