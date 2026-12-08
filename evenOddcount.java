public class evenOddcount {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 6, 78, 56, 84};
        int evenCount = 0;
        int oddCount = 0;
        for(int i = 0 ; i< arr.length; i++){
            if(arr[i] %2 == 0){
                evenCount++;
            }
            else{
                oddCount++;
            }
        }
        System.out.println("Even count:" + evenCount);
        System.out.println("Odd count:" + oddCount);
        
    }
}
