class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> freq = new HashMap<>() ;
        for(char ch:s.toCharArray()){
            freq.put(ch,freq.getOrDefault(ch,0)+1);
        }
        int n = freq.size() ;
        List<Integer> counts = new ArrayList<>(freq.values());
        Collections.sort(counts);

        int deletions = 0;
        for (int i = 0; i < n - k; i++) {
            deletions += counts.get(i);
        }
        return deletions;
    }
}