import java.util.Scanner;
public class EvenOrOdd02{
    public String EvenOrOdd(int num){
        //return num%2 == 0 ? "Even" : "Odd";       Or
        return (num & 1) != 1 ? "Even" : "Odd";
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        EvenOrOdd02 ob = new EvenOrOdd02();
        int num = sc.nextInt();
        System.out.println(ob.EvenOrOdd(num));
        sc.close();
    }
}