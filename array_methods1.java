import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class array_methods1 {
    public static void main(String[] args){

        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(3);
        System.out.println(list);
        
        //enterning number simultaneously
        List<Integer> ar_list =Arrays.asList(10,20,30);
        System.out.println(ar_list);

        //sorting 
        int[] arrt= new int[] {10,20,4,5,6,23,59};
        Arrays.sort(arrt, 3,arrt.length-1);
        System.out.println(Arrays.toString(arrt));

    }
    
}
