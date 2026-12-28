class Solution {
    public int smallestDivisor(int[] nums, int th) {
     int low = 1;
     int high  = 0;
     for(int num:nums) high = Math.max(high,num);
     int ans = 0 ;
     while(high>=low){
        int mid = low+(high-low)/2;
        int sum = 0 ; 
        for(int i =0;i<nums.length;i++){
            sum+=(nums[i] + mid-1)/mid;
        }
        if(sum>th){
            low = mid+1;
        }else{
            ans = mid;
            high=mid-1;
        }
   
     }
          return ans ;   
    }
}