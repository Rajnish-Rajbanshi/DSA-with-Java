package mypackage;

class Solution{
    public int[] sortArray(int[] array){
        int n=array.length;

        //Outer loop to run array
        for(int i=0;i<n;i++){
            // placing var to store current element index
            int Min_index=i;

            //Inner loop to get max/min element from array
            for(int j=i+1;j<n-i;j++){

                if(array[Min_index]>array[j])
                    // Storing Min val Index no.
                    Min_index=j;

                // Swapping values betwn min index no. and first element
                int temp=array[i];
                array[i]=array[Min_index];
                array[Min_index]=temp;
            }
        }
        return array;
    }
}
public class SelectionSorting {
    public static void main(String[] args){
        Solution sol=new Solution();
        int[] array={2,3,41,1,6,9,110};
        // Sending array to sort
        int[] sortedArray=sol.sortArray(array);
        for(int i:sortedArray)
            System.out.print(i+" ");
    }
}
