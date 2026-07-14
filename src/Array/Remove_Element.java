package Array;

public class Remove_Element {
    public static void main(String[] args) {
        int[] arr={0,1,2,2,3,0,4,2,5,6,7,8,9,2};
        int target = 2;
        int n = arr.length;
        int k =0;
        for(int i = 0;i<n;i++){
            if(arr[i]!=target){
                arr[k]=arr[i];
                k++;
            }
        }
        for(int j = 0;j<k;j++){
            System.out.print(arr[j]+" ");
        }
    }
}
