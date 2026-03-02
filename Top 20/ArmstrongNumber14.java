import java.util.Scanner;
class ArmstrongNumber14 {
    public String ArmstrongNumber(int N){
        int orgN = N;
        int sum = 0;
        int lenN = String.valueOf(N).length();
        while(N > 0){
            int temp = N % 10;
            sum += (int)(Math.pow(temp, lenN));
            N = N/10;
        }
        return sum == orgN ? "True" : "False";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArmstrongNumber14 ob = new ArmstrongNumber14();
        int N = sc.nextInt();
        System.out.println(ob.ArmstrongNumber(N));
        sc.close();
    }
}