import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an integer:");
        int a=sc.nextInt();
        int o=a;
        int rev=0;
        while(a>0){
            int digit=a%10;
            rev=rev*10+digit;
            a=a/10;
        }
if(rev==o){
    System.out.println("it is a palindrome");
}
else{
    System.out.println("it is not a palindrome");
}    
}
}
