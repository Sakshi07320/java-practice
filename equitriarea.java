import java.util.Scanner;
import java.lang.Math;
public class equitriarea {
   public static void main (String[] args){
        System.out.println("please enter side of equilateral triangle :");
Scanner in =new Scanner(System.in);
int side = in.nextInt();
double area=( Math.sqrt(3)* side*side )/4;
        System.out.println("area of the equilateral triangle is  :"+ area );




   }
}
