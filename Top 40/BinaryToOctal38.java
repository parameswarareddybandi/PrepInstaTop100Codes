import java.util.Scanner;

public class BinaryToOctal38 {
    public String BinaryToOctal(String str){
        int decimalNum = Integer.parseInt(str, 2);
        return Integer.toOctalString(decimalNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BinaryToOctal38 ob = new BinaryToOctal38();
        String str = sc.next();
        System.out.println(ob.BinaryToOctal(str));
        sc.close();
    }
}