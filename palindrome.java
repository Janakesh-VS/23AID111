import java.util.*;
public class palindrome {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=scan.nextInt();
        int reversed=0;
        int check=num;
        while (num!=0){
            reversed=reversed*10+(num%10);
            num=num/10;
        }
        if (reversed==check){
            System.out.println("It is a Palindrome!");
        }else{
            System.out.println("It is not a Palindrome!");
        }
        scan.close();
    }
}
