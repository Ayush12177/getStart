class Solution {

    class pairs {
        String first;
        int second;

        pairs(String f, int s) {
            this.first = f;
            this.second = s;
        }
    }

    public List<String> topKFrequent(String[] words, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        PriorityQueue<pairs> pq = new PriorityQueue<>((a, b) -> {
            if (a.second != b.second) {
                return b.second - a.second;
            }
            return a.first.compareTo(b.first);
        });

        for (String key : map.keySet()) {
            pq.add(new pairs(key, map.get(key)));
        }

        List<String> ans = new ArrayList<>();

        for (int i = 0; i < k; i++) {
            ans.add(pq.poll().first);
        }

        return ans;
    }
}