package Math;

public class LC2256 {
    public int minimumAverageDifference(int[] nums) {
        int n1 = nums.length;

        long tot = 0;

        for(int n:nums){
            tot += n;
        }

        long lsum = 0;
        long mdiff = Long.MAX_VALUE;
        int res = 0;

        for(int i=0; i<n1; i++){
            lsum += nums[i];

            long rsum = tot - lsum;

            long lavg = lsum /(i + 1);

            long ravg = 0;
            if(i != n1 - 1){
                ravg = rsum / (n1-i-1);
            }

            long diff = Math.abs(lavg - ravg);

            if(diff < mdiff){
                mdiff = diff;
                res = i;
            }
        }

        return res;
    }
}
