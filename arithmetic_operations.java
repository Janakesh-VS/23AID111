import java.util.*;
public class arithmetic_operations {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("Enter your choice:");
        int choice=scan.nextInt();
        System.out.println("Enter num1:");
        int num1=scan.nextInt();
        System.out.println("Enter num2");
        int num2=scan.nextInt();
        if (choice==1){
            int sum=num1+num2;
            System.out.println("Sum of two number is "+sum);
        }else if(choice==2){
            int diff=num1-num2;
            System.out.println("Difference of two number is "+diff);
        }else if(choice==3){
            int prod=num1*num2;
            System.out.println("Product of two number is "+prod);
        }else if(choice==4){
            double div=num1/num2;
            System.out.println("Division of two number is "+div);
        }else{
            System.out.println("Incorrect Choice!");
        }scan.close();
    }
}
