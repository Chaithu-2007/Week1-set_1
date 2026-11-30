import java.util.Scanner;

public class Largest_3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 3 integers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if((a>b)&&(a>c))
        {
            System.out.println("a is largest");
        }
        else if(b>c){
            System.out.println("B is largest");
        }
        else{
            System.out.println("C is largest");
        }

    }
    
}
