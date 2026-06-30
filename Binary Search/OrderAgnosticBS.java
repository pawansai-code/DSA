public class OrderAgnosticBS{
    public static void main(String[] args){
        // int[] arr = {-19, -12, -4, 0, 2, 4, 15, 18, 20, 28};
        int[] arr = {99, 80, 75, 22, 11, 10, 5, 2, -3};
        int target = 22;
        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans);
    }
    static int orderAgnosticBS(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        // find whether the arry=ay is sorted in ascending or descending
        boolean isAsc = arr[start] < arr[end];  //figureout ascending or descending
        // if (arr[start] < arr[end]){
        //     isAsc = true;
        // }
        // else{
        //     isAsc = false;
        // }


        while(start <= end){
            // find the middle element 
            // int mid = (start + end) / 2; 
            // this might be possible that  (start + end) can exceed the range off the integer 
            int mid = start + (end - start)/2;


            if (arr[mid] == target){
                return mid;
            }

            if (isAsc){   //apply this if its ascending
                if(target < arr[mid]){
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }
        
        else{    //apply this if its descending
                if(target > arr[mid]){
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}