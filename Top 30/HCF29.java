import java.util.Scanner;

public class HCF29 {
    public int Hcf(int N1, int N2){
        int max = Math.max(N1, N2);
        int res = 0;
        for(int i=max/2;i>0;i--){
            if(N1%i == 0 && N2%i == 0){
                res = i;
                break;
            }
        }
        return res;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HCF29 ob = new HCF29();
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        System.out.println(ob.Hcf(N1, N2));
        sc.close();
    }
}