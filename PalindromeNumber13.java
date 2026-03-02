import java.util.Scanner;
class PalindromeNumber13 {
    public String PalindromeNumber(int N){
        int orgN = N;
        int res = 0;
        while(N > 0){
            int temp = N % 10;
            res = res * 10 + temp;
            N = N/10;
        }
        return res == orgN ? "True" : "False";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PalindromeNumber13 ob = new PalindromeNumber13();
        int N = sc.nextInt();
        System.out.println(ob.PalindromeNumber(N));
        sc.close();
    }
}