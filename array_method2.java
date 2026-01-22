import java.util.Arrays;

public class array_method2 {

    public static void main(String[] args){

        //searching(binary search is the best method)
        int[] arr={2,4,5,6,7,33,54,23,32};

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        //O(logn)
        int key= 33;
        int index= Arrays.binarySearch(arr, key);
        // binary search gives negative value if key not found
        System.out.println("key found at "+index);



    }

}
