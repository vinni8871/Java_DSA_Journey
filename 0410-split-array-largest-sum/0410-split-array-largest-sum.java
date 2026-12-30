class Solution {
    public int splitArray(int[] nums, int k) {
        int start = 0 ; 
        int end = 0;
        for(int i=0;i<nums.length;i++){
            start = Math.max(start,nums[i]);
            end +=nums[i];
        }

        //start the Binary search
         
        while(start<end){
            int mid = start +(end-start)/2;

            int sum = 0;
            int piece = 1;
            for(int num : nums){
                if(sum+num>mid){
                    //dont get the number into that subarray
                    sum = num;
                    piece++;
                }else{
                    sum += num;
                }
            }

            if(piece>k){
                start = mid+1;
            }else{
                end = mid;
            }
            

        }
        return start; // here the start == end

        
    }
}