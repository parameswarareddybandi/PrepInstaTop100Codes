import java.util.Scanner;

public class GreatestOf2Numbers06 {
    public int GreatestOf2Numbers(int X, int Y){
        //return X >= Y ? X : Y;
        return Math.max(X, Y);
    }
    public static void main(String[] args) {
        GreatestOf2Numbers06 ob = new GreatestOf2Numbers06();
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        System.out.println(ob.GreatestOf2Numbers(X, Y));
        sc.close();
    }
}
