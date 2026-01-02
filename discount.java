import java.util.*;
public class discount {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the bill amount:");
        double bill=scan.nextDouble();
        if (bill>1000){
            System.out.println("Discount is applicable!");
        }else{
            System.out.println("Discount is not applicable");
        }scan.close();
    }
}
