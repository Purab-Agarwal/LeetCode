package Array;

public class Two_Sum_Problem {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9};
        int n = arr.length;
        int target = 9;
        boolean found = false;


        for(int i =0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j]==target){
                    found = true;
                    break;
                }
            }
            if(found)break;
        }
        if(found){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}
