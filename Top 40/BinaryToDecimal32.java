import java.util.Scanner;

public class BinaryToDecimal32 {
    public int BinaryToDecimal(int N){
        int res = 0;
        int len = String.valueOf(N).length();
        int i=0;
        while(i != len){
            int temp = N % 10;
            res = res + (temp * (int)(Math.pow(2, i)));
            i++;
            N = N/10;
        }
        return res;
        //take input as a string Ex: binary = "101010";
        //return Integer.parseInt(binary, 2); Output : 42
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        BinaryToDecimal32 ob = new BinaryToDecimal32();
        int N = sc.nextInt();
        System.out.println(ob.BinaryToDecimal(N));
        sc.close();
    }
}