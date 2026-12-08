public class largest {
    public static void main(String[] args) {
        int[] arr = {20, 40, 22, 10, 45};
        int largest = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > largest);
            largest = arr[i];
        }
        System.out.println("Largest element:" + largest);
    }
}
