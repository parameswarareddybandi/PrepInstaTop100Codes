import java.util.Scanner;

public class GCD31 {
    public int Gcd(int N1, int N2){
        int max = Math.max(N1, N2);
        int res = 0;
        for(int i=max/2;i>0;i--){
            if(N1 % i == 0 && N2 % i == 0){
                res = i;
                break;
            }
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        GCD31 ob = new GCD31();
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        System.out.println(ob.Gcd(N1, N2));
        sc.close();
    }
}