

import java.util.Arrays;
import java.util.Scanner;

public class array {
     public static void main (String[] args) {
    Scanner in = new Scanner(System.in);
   int[][] arr= new int[3][3];
   int count = 0;
   for (int i = 0; i < arr.length; i++) {
       
       for(int j=0;j<arr[0].length;j++){
        arr[i][j]=count;
        count++;
       }
   }

for (int i = 0; i < arr.length; i++) {
       System.out.println(Arrays.toString(arr[i]));
    
}

//  for (int i = 0; i < arr.length; i++) {
       
//        for(int j=0;j<arr[0].length;j++){
//        System.out.println(arr[i][j]);
//        }
//    }

}

}   




