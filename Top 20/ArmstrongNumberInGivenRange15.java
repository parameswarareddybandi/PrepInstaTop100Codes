import java.util.Scanner;
import java.util.ArrayList;

class ArmstrongNumberInGivenRange15 {
    public void ArmstrongNumberInGivenRange(int N1, int N2){
        ArrayList<Integer> arms = new ArrayList<Integer>();
        for(int i=N1;i<=N2;i++){
            int orgI = i;
            int dupI = i;
            int sum = 0;
            int lenI = String.valueOf(i).length();
            while(dupI > 0){
                int temp = dupI % 10;
                sum += (int)(Math.pow(temp, lenI));
                dupI = dupI/10;
            }
            if(sum == orgI ? true : false){
                arms.add(i);
            }
        }
        System.out.println(arms);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArmstrongNumberInGivenRange15 ob = new ArmstrongNumberInGivenRange15();
        int N1 = sc.nextInt();
        int N2 = sc.nextInt();
        ob.ArmstrongNumberInGivenRange(N1, N2);
        sc.close();
    }
}