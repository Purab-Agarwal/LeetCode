package Array;

public class Remove_Duplicates_From_Sorted_Array {
    public static void main(String[] args) {
        int[] arr = {0,0,1,1,2,2,3,4,4,4,5,5,6,7,7,7,8,9,9,9};
        int n = arr.length;
        int j =0;
        for(int i = 0;i<n;i++){
            if(arr[i] != arr[j]){
                j++;
                arr[j]=arr[i];
            }
        }
        for(int i = 0 ; i<=j;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
