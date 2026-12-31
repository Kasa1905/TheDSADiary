class Solution {
    public int leastBricks(List<List<Integer>> wall) {
        Map<Long, Long> map = new HashMap<>();
        long res = 0;
        for(List<Integer> x: wall){
            long cur = 0;
            
            for(int j=0;j<x.size()-1;++j){
                cur+= x.get(j);
                map.compute(cur, (k,v)->v==null?1:v+1);
                res = Math.max(res, map.get(cur));
            }
        }
        return wall.size()-(int)res;
        
    }
}