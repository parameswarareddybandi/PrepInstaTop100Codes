import java.util.Scanner;

public class GreatestOf3Numbers07 {
    public int GreatestOf3Numbers(int X, int Y, int Z){
        return X > Y && X > Z ? X : (Y > Z ? Y : Z);
    }
    public static void main(String[] args) {
        GreatestOf3Numbers07 ob = new GreatestOf3Numbers07();
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int Z = sc.nextInt();
        System.out.println(ob.GreatestOf3Numbers(X, Y, Z));
        sc.close();
    }
}
