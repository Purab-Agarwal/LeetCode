package Array;

public class Plus_One {
    public static void main(String[] args) {
        int[] arr={1,2,3,9};
        int n = arr.length;
        boolean incremented = false;
        for(int i=n-1;i>=0;i--){
            if(arr[i]<9){
                arr[i]++;
                incremented = true;
                break;
            }
            else{
                arr[i]=0;
            }
        }
        if(incremented){
            for(int ele : arr){
                System.out.print(ele+" ");
            }
        }
        else{
            int[] arr2=new int[n+1];
            arr2[0]=1;

            for(int ele : arr2){
                System.out.print(ele+" ");
            }
        }
    }
}
