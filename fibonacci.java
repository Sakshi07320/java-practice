import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args) {
        System.out.println("enter n :");
        Scanner in = new Scanner(System.in);
int n = in.nextInt();
 int ans = fibo(n);
        System.out.println("Nth fibonacci number is :"+ ans );


    }
static int fibo(int n){
    if(n==0){return 0 ;}
    if(n==1){return 1;}
   return fibo(n-1)+ fibo(n-2);

}


}
