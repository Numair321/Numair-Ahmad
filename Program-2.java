import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n=sc.nextInt();
        int c=1;
        for(int i=1;i<=n;i++){
           System.out.print(c+" ");
           c+=2;
        }
    }
}
