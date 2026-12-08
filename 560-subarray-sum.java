 import java.util.HashMap;
 class subarraysumequalsk {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        
        int prefix = 0;
        int ans = 0;
        
        for (int num : nums) {
            // 1. prefix me num add karo
            prefix += num;
            // 2. ans me map se prefix - k ki frequency add karo
           ans += map.getOrDefault(prefix-k,0);
            // 3. map me prefix ki frequency +1 karo
        map.put (prefix,map.getOrDefault(prefix,0)+1);
        }
        
        return ans;
    }


    public static void main(String[] args) {
        subarraysumequalsk s = new subarraysumequalsk ();
        int[] nums = {1, 1, 1};
        int k = 2;
        
        System.out.println(s.subarraySum(nums, k)); // answer 2 aana chahiye
    }
