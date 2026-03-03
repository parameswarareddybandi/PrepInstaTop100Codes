import java.util.Scanner;

public class OctalToBinary39 {
    public String OctalToBinary(String str){
        int decimalNum = Integer.parseInt(str, 8);
        return Integer.toBinaryString(decimalNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OctalToBinary39 ob = new OctalToBinary39();
        String str = sc.next();
        System.out.println(ob.OctalToBinary(str));
        sc.close();
    }
}