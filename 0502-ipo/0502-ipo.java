class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

        // ye pairs bnanNE  ke liye use kiya h humne
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(
                Collections.reverseOrder());

        // ynha pairs store kiye h
        for (int i = 0; i < capital.length; i++) {
            minHeap.add(new int[] { capital[i], profits[i] });
        }

        for (int i = 0; i < k; i++) {

            while (!minHeap.isEmpty() && minHeap.peek()[0] <= w) {
                maxHeap.add(minHeap.poll()[1]);
            }

            // agr koi bhi project nhi ho 
            if (maxHeap.isEmpty()) {
                break;
            }

            // profit 
            w += maxHeap.poll();
        }

        return w;
    }
}