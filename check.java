import java.util.*;
public class check {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=scan.nextInt();
        if (num>0){
            System.out.println("It is positive");
        } else if (num<0) {
            System.out.println("It is negative");
        } else{
            System.out.println("It is zero");
        } scan.close();

    }
}
