public class PivotIndex {
    static int returnPivotIndex(int[] nums) {
        int n = nums.length;
        int found = 0;
        int leftSum[] = new int[n];
        int rightSum[] = new int[n];
        leftSum[0] = nums[0];
        for (int i = 1; i < n; i++) leftSum[i] = leftSum[i - 1] + nums[i];
        rightSum[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) rightSum[i] = rightSum[i + 1] + nums[i];
        for (int i = 0; i < n; i++) {
            if (leftSum[i] == rightSum[i]) {
                found = i;
            }
        }
        return found;
    }

    public static void main(String[] args) {
        int nums[] = {1, 7, 3, 6, 5, 6};
        System.out.println(returnPivotIndex(nums));
    }
}
