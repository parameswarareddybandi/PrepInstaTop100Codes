import java.util.Scanner;
public class Factorial18 {
    public int Factorial(int N){
        if(N == 1){
            return 1;
        }
        return N * Factorial(N - 1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        Factorial18 ob = new Factorial18();
        System.out.println(ob.Factorial(N));
        sc.close();
    }
}