import java.util.Scanner;

public class LCM30 {
    public int Lcm(int N1, int N2, int HCF){
        return (N1 * N2)/HCF;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LCM30 ob = new LCM30();
        HCF29 hcf = new HCF29();
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        int HCF = hcf.Hcf(N1, N2);
        System.out.println(ob.Lcm(N1, N2, HCF));
        sc.close();
    }
}