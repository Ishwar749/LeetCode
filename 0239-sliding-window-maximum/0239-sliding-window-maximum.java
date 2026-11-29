class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int length = nums.length;

        Deque<Integer> queue = new ArrayDeque<>();
        queue.addFirst(nums[0]);

        for (int i = 1; i < k; i++) {
            addElement(nums[i], queue);
        }

        int[] answer = new int[(length - k) + 1];
        answer[0] = queue.peekFirst();

        int index = 1;

        for (int i = k; i < length; i++) {
            if (queue.peekFirst() == nums[i - k]) queue.pollFirst();
            addElement(nums[i], queue);

            answer[index] = queue.peekFirst();
            index++;
        }

        return answer;
    }

    private void addElement(int num, Deque<Integer> queue) {
        while (!queue.isEmpty() && queue.peekLast() < num) {
            queue.pollLast();
        }

        queue.addLast(num);
    }
}