
import java.util.Scanner;
public class methodsum{
    public static void main (String[] args){
Scanner in = new Scanner(System.in);
System.out.println(" enter two numbers :");
int a = in.nextInt();
int b = in.nextInt();
Sum(a,b);
    }
  static  void Sum(int a , int b){
 int sum= a+b;
 System.out.println("the sum of twonumbers is " + sum); }
}
