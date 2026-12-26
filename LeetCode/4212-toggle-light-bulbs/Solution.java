class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> res = new ArrayList<>() ;
        HashMap<Integer,Integer> freq = new HashMap<>() ;

        for(int b:bulbs){
            freq.put(b,freq.getOrDefault(b,0)+1);
        }

        for(int k:freq.keySet()){
            if(freq.get(k)%2!=0){
                res.add(k) ;
            }
        }
        Collections.sort(res) ;
        return res ;
    }
}