import java.util.Scanner;

public class OctalToDecimal33 {
    public int OctalToDecimal(int N){
        int res = 0;
        int len = String.valueOf(N).length();
        int i=0;
        while(i != len){
            int temp = N % 10;
            res = res + (temp * (int)(Math.pow(8, i)));
            i++;
            N = N/10;
        }
        return res;
        //String octal = "52";
        //int decimal = Integer.parseInt(octal, 8); Output : 42

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        OctalToDecimal33 ob = new OctalToDecimal33();
        int N = sc.nextInt();
        System.out.println(ob.OctalToDecimal(N));
        sc.close();
    }
}