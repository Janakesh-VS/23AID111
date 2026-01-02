import java.util.*;
public class special_num {
    public static void main(String[] args) {
        int sum=0;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=scan.nextInt();
    
        while (num>=0){
            sum=sum+num%10;
            num=Math.floorDiv(num, 10);
            if (num<=0){
                break;
            }
        }
        if (sum%2==0){
        
            System.out.println("It is a special number!");

        }else{
            System.out.println("It is not a special number!");
        }scan.close();
    }
}
