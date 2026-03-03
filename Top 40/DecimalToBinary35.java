import java.util.Scanner;
import java.util.ArrayList;

public class DecimalToBinary35 {
    public void DecimalToBinary(int N){
        //built-in method : Integer.toBinaryString(N); N is int
        ArrayList<Integer> res = new ArrayList<Integer>();
        while(N > 0){
            res.add(N%2);
            N = N/2;
        }
        for(int i=res.size()-1;i>=0;i--){
            System.out.print(res.get(i));
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        DecimalToBinary35 ob = new DecimalToBinary35();
        int N = sc.nextInt();
        ob.DecimalToBinary(N);
        sc.close();
    }
}