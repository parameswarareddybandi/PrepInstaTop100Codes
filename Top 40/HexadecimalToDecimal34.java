import java.util.Scanner;

public class HexadecimalToDecimal34 {
    public int HexadecimalToDecimal(String str){
        int res = 0;
        int len = str.length();
        char[] chars = str.toCharArray();
        int i = 0;
        for(int j= chars.length-1;j>=0;j--){
            if(chars[j] >= 'A' && chars[j] <= 'F'){
                switch(chars[j]){
                    case 'A':
                        res = res + (10 * (int)(Math.pow(16, i)));
                        i++;
                        break;
                    case 'B':
                        res = res + (11 * (int)(Math.pow(16, i)));
                        i++;
                        break;
                    case 'C':
                        res = res + (12 * (int)(Math.pow(16, i)));
                        i++;
                        break;
                    case 'D':
                        res = res + (13 * (int)(Math.pow(16, i)));
                        i++;
                        break;
                    case 'E':
                        res = res + (14 * (int)(Math.pow(16, i)));
                        i++;
                        break;
                    case 'F':
                        res = res + (15 * (int)(Math.pow(16, i)));
                        i++;
                        break;
                }
            }
            else{
                int temp = Character.getNumericValue(chars[j]); // char into int
                res = res + (temp * (int)(Math.pow(16, i)));
                i++;
            }
        }
        return res;
        //String hex = "2a";
        //int decimal = Integer.parseInt(hex, 16); Output : 42

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        HexadecimalToDecimal34 ob =  new HexadecimalToDecimal34();
        String str = sc.next();
        System.out.println(ob.HexadecimalToDecimal(str));
        sc.close();
    }
}