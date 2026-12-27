
import java.util.Scanner;

public class MaxAndMin {
    public static void main(String[] args) {
        int[] arr = new int[3]; // write methods for finding max and min
try(Scanner in =new Scanner(System.in)){
for (int i = 0; i < arr.length; i++) {
    System.out.println("enter element number " + (i+1)) ;
arr[i]=in.nextInt();

}}


int maximum = max(arr);
int minimum = min(arr);

System.out.println("the maximum of three numbers is :"+ maximum);
System.out.println("the minimum of three numbers is :"+ minimum);

    }
    static int max(int[] array){
        int max= array[0];
        for (int i = 1;i < array.length; i++) {
            if(max < array[i]){
                max=array[i];
        }
 }
return max;
    }
static int min(int[] array){
        int min= array[0];
        for (int i = 1;i < array.length; i++) {
            if(min > array[i]){
                min=array[i];
        }
 }
return min;
    }

}
