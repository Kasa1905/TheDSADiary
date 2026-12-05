class Solution {
    public int reachNumber(int target) {
        if(target<0){
            target*=-1;
        }
        
        int start = 1;
        int end = target; 
        int numMoves = 0;
        long finalPosition = 0;
        
        while(start<=end){
            int mid = start+(end-start)/2;
            long sum = (long)mid*(mid+1)/2;
            
			
            if(sum>=target){
                finalPosition = sum;
                numMoves = mid;
                end = mid-1;
            }
            else{
                start = mid+1;
              }
          }
            
        int difference = (int)(finalPosition - target);
                if(difference%2!=0){

                    if((numMoves+1)%2!=0){
                        numMoves+=1;
                    }
                    else{
                        numMoves+=2;
                    }  
                }
     return numMoves;           
    }        
}