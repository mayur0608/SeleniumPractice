package ExceptionHandling;

import java.lang.reflect.Array;

public class leftRotateByK {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};

        rotateArray(arr,2);
        printArray(arr);

    }

    private static void printArray(int[] arr) {

        for(int num:arr){
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void rotateArray(int[] arr,int k)
    {
        int n=arr.length;
    reverseArray(arr,0,n-1);
    reverseArray(arr,0,k-1);
    reverseArray(arr,k,n-1);
    }

    //Reverse the complete array..then reverse the array from 0 to k-1 then k to n-1
    public static void reverseArray(int[] arr, int start, int end) {
        while (start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

}
