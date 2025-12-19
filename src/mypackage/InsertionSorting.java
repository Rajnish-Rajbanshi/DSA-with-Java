package mypackage;

class Solution{
    public int[] sortArray(int[] array){
        int n=array.length;
        //Outer loop to run array
        for(int i=0;i<n-1;i++){
            
            // Inner loop to compare two val from left side and sort it 
            for(int j=i+1;j>0;j--){

                // comparing values and swapping
                if(array[j]>array[j-1]) {
                    int temp=array[j];
                    array[j]=array[j-1];
                    array[j-1]=temp;                    
                } else {
                    break;
                }
            }
        }
        return array;
    }
}

public class InsertionSorting {
    public static void main(String[] args){
        Solution sol=new Solution();
        int[] array={-11,0,22};
        // Sending array to sort
        int[] sortedArray=sol.sortArray(array);
        for(int i:sortedArray)
            
            System.out.print(i+" ");
    }
}
