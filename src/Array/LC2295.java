package Array;
import java.util.*;

public class LC2295 {
    public int[] arrayChange(int[] nums, int[][] operations){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i);
        }

        for(int[] op: operations){
            int ovalue = op[0];
            int nvalue = op[1];

            int idx = map.get(ovalue);

            nums[idx] = nvalue;

            map.remove(ovalue);
            map.put(nvalue, idx);
        }

        return nums;
    }
}
