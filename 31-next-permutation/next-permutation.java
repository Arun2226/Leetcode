class Solution {
    public void nextPermutation(int[] nums) {
        int p = -1;
        int n = nums.length;

        for (int i = n-2; i >= 0; i--) {
            if (nums[i] < nums[i+1]) {
                p = i;
                break;
            }
        }

        if (p != -1) {
            for (int i = n-1; i > p; i--) {
                if (nums[i] > nums[p]) {
                    swap(nums, p, i);
                    break;
                }
            }
        }

        reverse(nums, p+1, n-1);
    }

    public static void reverse(int[] A, int s, int e) {
        while (s < e) {
            int temp = A[s];
            A[s] = A[e];
            A[e] = temp;
            s++;
            e--;
        }
    }

    public static void swap(int[] A, int i, int j) {
        int temp = A[i];
        A[i] = A[j];
        A[j] = temp;
    }
}