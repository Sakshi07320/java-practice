import java.util.Scanner;

public class areaofrectangle {
   public static void main (String[] args){
    System.out.println("please enter the first side of rectangle:");
        Scanner in = new Scanner(System.in);
        int firstside=in.nextInt();
        System.out.println("please enter the second side of rectangle:");
        
        int secondside=in.nextInt();
        double area = firstside*secondside;
        System.out.println("area of rectangle:" + area);


   }
}
