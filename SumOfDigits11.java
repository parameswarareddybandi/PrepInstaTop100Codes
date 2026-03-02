import java.util.Scanner;
class SumOfDigits11 {
    public int SumOfDigits(int N){
        int sum = 0;
        while(N > 0){
            int temp = N % 10;
            sum += temp;
            N = N/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SumOfDigits11 ob = new SumOfDigits11();
        int N = sc.nextInt();
        System.out.println(ob.SumOfDigits(N));
        sc.close();
    }
}