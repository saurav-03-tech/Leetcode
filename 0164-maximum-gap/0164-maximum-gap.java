class Solution {
    public int maximumGap(int[] nums) {
        if(nums.length<2) return 0;
        Arrays.sort(nums);
        int n=nums.length;
        int max=nums[1]-nums[0];
        for(int i=0;i<n-1;i++){
            int d=nums[i+1]-nums[i];
            if(d>max){
                max=d;
            }
            
        }return max;
    }
}


