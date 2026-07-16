package Array;

public class Search_Insert_Position {
    public static void main(String[] args) {
        // I am using lenear search
        int[] arr={1,2,3,4,5,6,7,8,9};
        int target = 3;
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(arr[i]>=target){
                System.out.println(i);
                break;
            }
        }
        System.out.println(n);
    }
}
