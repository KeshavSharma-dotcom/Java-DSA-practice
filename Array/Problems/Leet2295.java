public int[] arrayChange(int[] nums, int[][] operations) {
    int n = nums.length;
    int m = operations.length;
    int[] idx = new int[1_000_001];
    for (int i=0;i<n;i++) {
        idx[nums[i]] = i;
    }

    for (int i=0;i<m;i++) {
        int k = idx[operations[i][0]];
        nums[k] = operations[i][1];
        idx[operations[i][1]] = k;
    }
    return nums;
}

void main() {
}