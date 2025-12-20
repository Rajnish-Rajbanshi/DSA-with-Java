package mypackage;

import java.util.Arrays;
// whenever the Q. says to sort an array from range (1 -> N)
// Cyclic Sorting problem
class Solution{
   public int[] sortArray(int[] array){
      int i=0;
      
      // using while loop to iterate upto (n-1) index
      while(array[i]>=1 && array[i]<=array.length && i<array.length){
         // store val of ith index as its req index to be positioned
         int correct_ind=array[i]-1;

         // comparing elemnts from present arr and req element in array
         if(array[i] != array[correct_ind]){
            //swap(array,i,correct_ind);
            int temp=array[i];
            array[i]=array[correct_ind];
            array[correct_ind]=temp;
         } else // if the element is correctly indexed, then increment outer loop
            i++;
      }
      return array;
   }
}
public class CycleSorting {
   public static void main(String[] arrgs){
      int[] array={3,2,1,5,5,4};
      Solution sol=new Solution();
      sol.sortArray(array);
      System.out.println(Arrays.toString(array));          
   }
}
