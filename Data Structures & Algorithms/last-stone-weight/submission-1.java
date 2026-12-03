class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder()); 
        //colelctions reverseorder makes it a maxheap
        for (int stone : stones) {
            max.offer(stone);
        }

        while (max.size() > 1) {
            int first = max.poll();
            int second = max.poll();
            if (first > second) {
                max.offer(first-second);
            }
        }
        
        return max.isEmpty() ? 0 : max.poll();
    }
}
