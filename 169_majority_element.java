class Solution {
    public int majorityElement(int[] nums) {
        int m=0;
        int count=0;
        for(int x:nums){
            if(count==0){
                m=x;
                count=count+1;
            }else{
                if(m==x){
                    count=count+1;
                }
                else{
                    count=count-1;
                }
            }
        }    
        return m;
        }
      
    
}