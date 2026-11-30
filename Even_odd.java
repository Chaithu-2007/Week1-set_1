import java.util.Scanner;
class Even_odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter an integers:");
        int a=sc.nextInt();
        String res=(a%2==0)?"even":"odd";
        System.out.println("Result:"+res);
    }
    
}
