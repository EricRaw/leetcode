package simple100;

import java.util.PriorityQueue;

public class N215KthLargestElementinanArray {
    public static void main(String[] args) {
        int[] nums = {22, 33, 44, 666, 2};
        int k = 2;
        System.out.println(findKthLargest(nums, 2));
    }

    public static int findKthLargest(int[] nums, int k) {
        // 小顶堆，堆顶是当前 k 个最大元素中最小的那个
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            if (minHeap.size() < k) {
                minHeap.add(num);
            } else if (num > minHeap.peek()) {
                minHeap.poll();
                minHeap.add(num);
            }
        }

        return minHeap.peek();
    }
}
