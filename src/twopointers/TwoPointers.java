package twopointers;

import java.util.HashSet;
import java.util.Set;

public class TwoPointers {
    public static int[] twoPointers(int[] nums) {
        Set<Integer> set = new HashSet<>();

        for (int i : nums) {
            set.add(i);
        }

        return set.stream().mapToInt(integer -> integer).toArray();
    }
}
