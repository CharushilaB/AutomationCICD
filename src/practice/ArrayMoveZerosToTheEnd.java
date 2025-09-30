package practice;

import java.util.Arrays;
class ArrayMoveZerosToTheEnd {
    public static void main(String[] args) {
        int[] arr = {0,3,0,1,0,8,0,7};
        moveZeros(arr);
        System.out.println("Array after moving zeros to the end: "+Arrays.toString(arr));
    }
    public static void moveZeros(int[] arr){
        int index = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != 0){ // non-zero elements moved forward
                arr[index++] = arr[i];
            }
        }
        while(index < arr.length){ 
            arr[index++] = 0; //zeros added in remaining array places
        }
    }
}

// to remember -> while(index<arr.length)

/* to move zeros forward use below logic
public static void moveZeros(int[] arr){
int n = arr.length;
int index = arr.length-1;
for(int i=n-1; i>=0; i--){
    if(arr[i] != 0){
        arr[index--] = arr[i];
    }
}
while(index>=0){
    arr[index--] = 0;
}*/