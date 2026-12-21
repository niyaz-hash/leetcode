class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer,Integer> count = new HashMap<>();


        for (int n : arr)
            count.put(n,count.getOrDefault(n,0) + 1);

        Set<Integer> st = new HashSet<>(count.values());

        if (st.size() == count.size())
            return true;
        return false;
    }
}