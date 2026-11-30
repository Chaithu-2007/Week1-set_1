import java.util.Scanner;

public class SumofDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an integer:");
        int a=sc.nextInt();

        int sum=0;
        while(a>0){
            int digit=a%10;
            sum=sum+digit;
            a=a/10;
        }
        System.out.println("Sum of digits:"+sum);
    
}
}
