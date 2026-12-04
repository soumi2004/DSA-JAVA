package Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class InsertionSort {

    static  void insertion(int[] arr){
        for(int i = 0; i < arr.length-1; i++){
            for(int j = i+1; j > 0; j--){

                 // If the current element is smaller, swap them
                 
                if(arr[j] < arr[j-1]){
                    swap(arr,j,j-1);
                } else {
                    break;
                }
            }
        }
    
    }

     // Method to swap two elements
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

    // Array-Size
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Array-Element
        System.out.print("Enter the element of array: ");
        for(int i = 0; i < arr.length; i++){
             arr[i] = sc.nextInt();
        }

       insertion(arr);
        System.out.println("Sorted array: " + Arrays.toString(arr));

    sc.close();
    }
    }

