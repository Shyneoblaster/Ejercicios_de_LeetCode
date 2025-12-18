package EasyProblems;

import java.util.HashMap;
import java.util.Arrays;

public class P1_Two_Sum {
    public static void main(String[] args) {
        int[] result = twoSum(new int[]{2, 5, 7, 11}, 9);
        System.out.println(result != null ? Arrays.toString(result) : "No hay solución");
    }

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> indices = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int x = target - nums[i];
            if (indices.containsKey(x)) {
                return new int[]{indices.get(x), i};
            }
            indices.put(nums[i], i);
        }
        return null;
    }
}
