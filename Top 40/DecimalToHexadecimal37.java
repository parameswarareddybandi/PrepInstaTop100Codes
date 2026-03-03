import java.util.Scanner;
import java.util.ArrayList;

public class DecimalToHexadecimal37 {
    public void DecimalToHexadecimal(int N){
        //built-in method : Integer.toHexString(N); N is int
        ArrayList res = new ArrayList();
        while(N > 0){
            int temp = N%16;
            if(temp > 9){
                switch (temp){
                    case 10:
                        res.add('a');
                        N = N/16;
                        break;
                    case 11:
                        res.add('b');
                        N = N/16;
                        break;
                    case 12:
                        res.add('c');
                        N = N/16;
                        break;
                    case 13:
                        res.add('d');
                        N = N/16;
                        break;
                    case 14:
                        res.add('e');
                        N = N/16;
                        break;
                    case 15:
                        res.add('f');
                        N = N/16;
                        break;
                }
            }
            else{
                res.add(temp);
                N = N/16;
            }
        }
        for(int i=res.size()-1;i>=0;i--){
            System.out.print(res.get(i));
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        DecimalToHexadecimal37 ob = new DecimalToHexadecimal37();
        int N = sc.nextInt();
        ob.DecimalToHexadecimal(N);
        sc.close();
    }
}