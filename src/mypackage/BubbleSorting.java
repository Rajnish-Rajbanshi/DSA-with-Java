package mypackage;
class Solution{
    public int[] sortArray(int[] array){
        int n=array.length;
        //Outer loop to run array
        for(int i=0;i<n-1;i++){
            // created bool val for reducing time complexity
            boolean swapped=false;
            // Inner loop to compare two current and next val 
            for(int j=0;j<n-i-1;j++){
                // comparing values and swapping
                if(array[j]>array[j+1]){
                    int temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                    // after 1st iteration -> determine if array is sorted or not
                    swapped=true;
                }
            }
             // If array is sorted , then break the program
                if(!swapped) //(!swapped) = (swapped==false)
                    break;
        }
        return array;
    }

}

public class BubbleSorting {
    public static void main(String[] args){
        Solution sol=new Solution();
        int[] array={2,3,41,1,0};
        // Sending array to sort
        int[] sortedArray=sol.sortArray(array);
        for(int i:sortedArray)
            System.out.print(i+" ");
    }
}
