class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> min = new PriorityQueue<>();

        for (int stone : stones) {
            min.offer(-stone);
        }

        while (min.size() > 1) {
            int first = min.poll();
            int second = min.poll();
            if (first < second) {
                min.offer(first-second);
            }
        }
        min.offer(0);
        return Math.abs(min.peek());
    }
}
