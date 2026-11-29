class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        Deque<Integer> queue = new ArrayDeque<>();
        int[] answer = new int[nums.length - k + 1];

        for (int i = 0; i < nums.length; i++) {
            while (!queue.isEmpty() && queue.peekFirst() <= i - k) {
                queue.pollFirst();
            }

            addElement(i, nums, queue);

            if (i - k >= -1) {
                answer[i - k + 1] = nums[queue.peekFirst()];
            }
        }

        return answer;
    }

    private void addElement(int index, int[] nums, Deque<Integer> queue) {
        while (!queue.isEmpty() && nums[queue.peekLast()] < nums[index]) {
            queue.pollLast();
        }

        queue.addLast(index);
    }
}