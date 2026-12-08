public class positiveArray {
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
        boolean allPositive = true;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] <= 0){
                allPositive = false;
                break;
            }
        }
        if(allPositive){
            System.out.println("All elements are positive.");
        } else {
            System.out.println("Not all elements are positive.");
        }
    }
}
