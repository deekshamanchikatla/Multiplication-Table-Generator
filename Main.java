import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:");
        int n = sc.nextInt();
        System.out.print("Enter lmit:");
        int limit = sc.nextInt();
        for(int i = 1;i<=limit;i++){
            System.out.println(n + " X " + i + " = " +(n*i));
        }
    }
}
