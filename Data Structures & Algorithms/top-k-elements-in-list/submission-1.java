

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int n : nums) {
            freqMap.put(n, freqMap.getOrDefault(n, 0) + 1);
        }

        ArrayList<Integer> list = new ArrayList<>(freqMap.keySet());

        Collections.sort(list, (a, b) -> freqMap.get(a) - freqMap.get(b));

        int[] arr = new int[k];
        int p = list.size() - 1;
        while (k > 0 && p >= 0) {
            k--;
            arr[k] = list.get(p);
            p--;
        }
        
        return arr;
    }
}
