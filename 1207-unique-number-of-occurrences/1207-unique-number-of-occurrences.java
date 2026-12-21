class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> count = new HashMap<>();


        for (int n : arr)
            count.put(n,count.getOrDefault(n,0) + 1);

        Set<Integer> st = new HashSet<>(count.values());
        int[] ct = count.values().stream().mapToInt(Integer::intValue).toArray();

        if (st.size() == ct.length)
            return true;
        return false;
    }
}