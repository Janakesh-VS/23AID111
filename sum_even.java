import java.util.*;
public class sum_even {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int count=0;
        System.out.println("Enter a number:");
        int num=scan.nextInt();
        for (int i=1;i<=num; i++){
            if (i%2==0){
                count+=i;
            }
        }
        System.out.println(count);
        scan.close();
    }
}
