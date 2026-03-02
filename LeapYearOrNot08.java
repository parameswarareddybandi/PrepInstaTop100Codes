import java.util.Scanner;
public class LeapYearOrNot08 {
    public String LeapYearOrNot(int Year){
        return Year % 4 == 0 ? (Year % 100 == 0 ? (Year % 400 == 0 ?  "Leap Year" : "Not a Leap year"): "Leap Year") : "Not a Leap Year";
        // divisible by 4 but not 100 - leap year
        // divisible by 4 and 100 and 400 - leap year
        // divisible by 4 and 100 but not 400 - not a leap year
        // not divisible by 4 - not a leap year
    }
    public static void main(String[] args) {
        LeapYearOrNot08 ob = new LeapYearOrNot08();
        Scanner sc = new Scanner(System.in);
        int Year = sc.nextInt();
        System.out.println(ob.LeapYearOrNot(Year));
        sc.close();
    }
}
