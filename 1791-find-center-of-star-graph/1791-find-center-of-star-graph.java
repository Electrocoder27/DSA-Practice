class Solution {
    public int findCenter(int[][] edges) {
        int centre  = 0;
        HashMap<Integer,Integer> freq = new HashMap<>() ;
        for(int [] e:edges){
            int u = e[0];
            int v = e[1] ;

            freq.put(u,freq.getOrDefault(u,0)+1) ;
            freq.put(v,freq.getOrDefault(v,0)+1) ;
        }
        int maxconn = Integer.MIN_VALUE ;
        for(int k:freq.keySet()){
            if(freq.get(k)>maxconn){
                maxconn = freq.get(k) ;
                centre = k ;
            }
        }
        return centre ;
    }
}