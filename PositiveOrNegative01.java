import java.util.Scanner;
public class PositiveOrNegative01{
    public int PostiveOrNegative(int num){
        if(num == 0)
            return 0;               // for Zero value
        else 
            return num > 0 ? 1: -1; // for posivtive values - 1, negative values -1
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        PositiveOrNegative01 ob = new PositiveOrNegative01();
        int num = sc.nextInt();
        System.out.println(ob.PostiveOrNegative(num));
        sc.close();

    }
}