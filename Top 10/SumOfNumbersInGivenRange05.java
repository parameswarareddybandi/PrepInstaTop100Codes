import java.util.Scanner;
public class SumOfNumbersInGivenRange05 {
    public int SumOfNumbersInGivenRange(int N1, int N2){
        int sum = 0;
        for(int i=N1;i<=N2;i++){
            sum += i;
        }
        return sum;

        // or use formula sum = (N2 * (N2 + 1))/2 - (N1 * (N1 + 1))/2 + N1;
    }
    public static void main(String[] args) {
        SumOfNumbersInGivenRange05 ob = new SumOfNumbersInGivenRange05();
        Scanner sc = new Scanner(System.in);
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        System.out.println(ob.SumOfNumbersInGivenRange(N1, N2));
        sc.close();
    }
}
