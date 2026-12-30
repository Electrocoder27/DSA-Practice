class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length ;
        HashMap<String,Integer> freq = new HashMap<>() ;

        for(int i =0; i<n; i++){
            String str = arr[i] ;
            freq.put(str,freq.getOrDefault(str,0)+1) ;
        }
        ArrayList<String> resarr = new ArrayList<>() ;
        for(String str: arr){
            if(freq.get(str) == 1){
                resarr.add(str) ;
            }
            else{
                continue;
            }
        }
        if(resarr.size() <k){
            return "" ;
        }
        return resarr.get(k-1) ;
    }
}