import java.util.Scanner;
public class PowerOfANumber19 {
    public int PowerOfANumber(int N, int Pow){
        //return (int)(Math.pow(N, Pow));
        int i=1;
        int res=1;
        while(i <= Pow){
            res = res * N;
            i++;
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int Pow = sc.nextInt();
        PowerOfANumber19 ob = new PowerOfANumber19();
        System.out.println(ob.PowerOfANumber(N, Pow));
        sc.close();
    }
}