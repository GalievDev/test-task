package twosum;

public class TwoSum {
    public static String twoSum(int[] arr, int target) {
        String result = "%d + %d = %d";

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    result = result.formatted(arr[i], arr[j], target);
                }
            }
        }
        return result;
    }
}
