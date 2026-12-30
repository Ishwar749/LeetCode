class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> sumCount = new HashMap<>();
        sumCount.put(0, 1);
        int curSum = 0;
        int totalSubarrays = 0;

        for (int i = 0; i < nums.length; i++) {
            curSum += nums[i];
            int searchSum = curSum - k;

            if (sumCount.containsKey(searchSum))
                totalSubarrays += sumCount.get(searchSum);

            sumCount.put(curSum, sumCount.getOrDefault(curSum, 0) + 1);
        }

        return totalSubarrays;
    }
}