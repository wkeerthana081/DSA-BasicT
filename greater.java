public class greater{
    public static void main(String[] args){
        //Write a Java program to count how many elements are greater than a given number.
        int[] arr = {1, 3, 5, 7, 9};
        int givenNumber = 4;
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] > givenNumber){
                count++;
            }
        }
        System.out.println("Number of elements greater than " + givenNumber + ": " + count);
    }
}