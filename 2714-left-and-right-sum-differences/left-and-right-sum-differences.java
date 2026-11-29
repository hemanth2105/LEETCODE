class Solution {
    public int[] leftRightDifference(int[] nums) {

        int n = nums.length;

        int[] a = new int[n];
        int[] b = new int[n];

        a[0] = 0;
        b[n-1] = 0;

        for(int i = 1; i < n; i++) {
            a[i] = a[i-1] + nums[i-1];
        }

        for(int j = n-2; j >= 0; j--) {
            b[j] = b[j+1] + nums[j+1];
        }

        for(int k = 0; k < n; k++) {
            nums[k] = Math.abs(a[k] - b[k]);
        }

        return nums;
    }
}