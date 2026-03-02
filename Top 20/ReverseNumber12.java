import java.util.Scanner;
class ReverseNumber12 {
    public int ReverseNumber(int N){
        int res = 0;
        while(N > 0){
            int temp = N % 10;
            res = res * 10 + temp;
            N = N/10;
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReverseNumber12 ob = new ReverseNumber12();
        int N = sc.nextInt();
        System.out.println(ob.ReverseNumber(N));
        sc.close();
    }
}