import java.util.Scanner;
public class SumOfFirstNNaturalNumbers03 {
    public int SumOfFirstNNaturalNumbers(int N){
        return (N * (N + 1))/2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        SumOfFirstNNaturalNumbers03 ob = new SumOfFirstNNaturalNumbers03();
        System.out.println(ob.SumOfFirstNNaturalNumbers(N));
        sc.close();
    }
}
