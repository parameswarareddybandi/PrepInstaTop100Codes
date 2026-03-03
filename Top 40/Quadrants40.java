import java.util.Scanner;

public class Quadrants40 {
    public String Quadrants(int X, int Y){
        String res = "";
        if(X == 0 && Y == 0)
            res = "Origin";
        else if(X == 0 && Y!= 0)
            res = "Y-axis";
        else if(X != 0 && Y == 0)
            res = "X-axis";
        else if(X > 0 && Y > 0)
            res = "First Quadrant";
        else if(X < 0 && Y > 0)
            res = "Second Quadrant";
        else if(X < 0 && Y < 0)
            res = "Third Quadrant";
        else
            res = "Fourth Quadrant";

        return res;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quadrants40 ob = new Quadrants40();
        int X = sc.nextInt();
        int Y = sc.nextInt();
        System.out.println(ob.Quadrants(X, Y));
        sc.close();
    }
}