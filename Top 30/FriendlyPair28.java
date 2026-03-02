import java.util.Scanner;

public class FriendlyPair28 {
    public String FriendlyPair(int N1, int N2){
        int sum1 = 0;
        int sum2 = 0;
        for(int i=1;i<=(int)N1/2;i++){
            if(N1 % i == 0){
                sum1 += i;
            }
        }
        for(int i=1;i<=(int)N2/2;i++){
            if(N2 % i == 0){
                sum2 += i;
            }
        }

        Double ratio1 = (double)sum1/N1;
        Double ratio2 = (double)sum2/N2;

        if(ratio1 == ratio2){
            return "Friendly Pair";
        }
        return "Not A Friendly Pair";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        FriendlyPair28 ob = new FriendlyPair28();
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        System.out.println(ob.FriendlyPair(N1, N2));
        sc.close();
    }
}