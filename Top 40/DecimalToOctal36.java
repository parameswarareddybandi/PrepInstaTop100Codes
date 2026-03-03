import java.util.Scanner;
import java.util.ArrayList;

public class DecimalToOctal36 {
    public void DecimalToOctal(int N){
        //built-in method : Integer.toOctalString(N); N is int
        ArrayList<Integer> res = new ArrayList<Integer>();
        while(N > 0){
            res.add(N%8);
            N = N/8;
        }
        for(int i=res.size()-1;i>=0;i--){
            System.out.print(res.get(i));
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        DecimalToOctal36 ob = new DecimalToOctal36();
        int N = sc.nextInt();
        ob.DecimalToOctal(N);
        sc.close();
    }
}