class Solution {
    public int minLights(int[] lights) {
        int n = lights.length ;
        int [] diff = new int[n];
       // marking the illuminated and non-illuminated ones
        for(int i=0;i<n;i++){
            int v = lights[i] ;
            if(v>0){
                int l = Math.max(0,i-v) ;
                int r = Math.min(n-1,i+v) ;

                diff[l] +=1;
                if(r+1 <n){
                    diff[r+1] -= 1 ;
                }
            }
        }
        int coverage = 0;
        int count = 0;
        for(int i =0;i<n;i++){
            coverage += diff[i] ;

            if(coverage == 0){
                count++ ;
                coverage +=1 ;

                int r = Math.min(n-1,i+2) ;

                if(r+1 <n){
                    diff[r+1] -= 1;
                }
            }
        }
        return count ;
    }
}