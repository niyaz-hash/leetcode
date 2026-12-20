class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Map <Integer,Integer> count = new HashMap<>();
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for (int n: nums1)
            s1.add(n);

        for (int n: nums2)
            s2.add(n);        

        for (int n : s1){
            count.put(n, count.getOrDefault(n,0) + 1);
        }

        for (int n : s2){
            count.put(n, count.getOrDefault(n,0) + 1);
        }
        
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> first = new ArrayList<>();
        List<Integer> second = new ArrayList<>();
        int it = 0;
        
        for (int n : s1){
            if (count.getOrDefault(n,0) == 1){
                first.add(n);
                it++;
            }
        }
        it = 0;
        for (int n : s2){
            if (count.getOrDefault(n,0) == 1){
                second.add(n);
                it++;
            }
        }
        result.add(first);
        result.add(second);

        return result;
    }
}