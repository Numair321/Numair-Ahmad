import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int n=sc.nextInt();
        int x;
        if(n%2!=0){
            x=n;
        }else{
            x=n-1;
        }
        int c=1;
        for(int i=1;i<=x;i++){
           System.out.print(c+" ");
           c+=2;
        }
    }
}
