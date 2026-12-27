import java.util.Scanner;
import java.lang.Math;


public class isoscelesarea {
        public static void main (String[] args){
 Scanner in = new Scanner(System.in);
 System.out.println("enter the length of equal side:");
int a =in.nextInt();
 System.out.println("enter the length of other side:");
int b = in.nextInt();
double area;
double t = (b*b)*(4*(a*a)-(b*b))/16 ;// t=area*area
area = Math.sqrt(t);
 System.out.println("area of the isosceles triangle is:"+ area);




}
}
