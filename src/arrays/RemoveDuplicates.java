package arrays;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
    static void main() {
        int arr[] = {1, 2, 3, 2, 7, 4, 5, 6, 4};
        Set<Integer> set=new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
        System.out.println(set);

    }
}
