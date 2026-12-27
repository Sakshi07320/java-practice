import java.util.Scanner;

public class digitsofinteger {
    public static void main(String[] args) {
// subtract the product and sum of digits of an integer
    System.out.println("please enter the integer:");
Scanner in = new Scanner(System.in);
int num = in.nextInt(); 
int product =1;
int sum = 0;

while(num%10!=0){
 
   int rem = num%10;
    product *= rem;
    sum += rem;

    num/=10;
}

 System.out.println(product -sum);
  

    } 
}
