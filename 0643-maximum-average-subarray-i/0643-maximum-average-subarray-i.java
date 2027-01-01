class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        double slide=0;
        for(int i =0;i<k;i++){
            slide+=nums[i];
        }
        double max=slide;
        for (int i =k;i<n;i++){
            slide+=nums[i]-nums[i-k];
            double sum=slide;
            max=Math.max(max,sum);
        }
        return max/k;
    }
}