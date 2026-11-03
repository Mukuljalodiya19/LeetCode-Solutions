class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
         
         return atMost(nums , k) - atMost(nums, k-1);
    }
        private int  atMost(int[] nums, int k){
            if (k == 0){
                return 0;
            }
            int left = 0;
            int count = 0;
            HashMap <Integer,Integer> map = new HashMap<>();

            for(int right = 0; right<nums.length;right++){
                map.put(nums[right], map.getOrDefault(nums[right],0)+1);
                while(map.size()>k){
                    int elem = nums[left];
           if(map.get(elem)==1){
            map.remove(elem);
           }else{
            map.put(elem , map.get(elem)-1);
           }
           left++;
                }
                count+= right-left+1;
            }
            return count;

        }
    }
