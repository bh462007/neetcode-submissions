class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map=new HashMap<>();
        int ele=nums.length/2;

        for(int num:nums){
        int count=map.getOrDefault(num,0)+1;
        
        if(count>ele){
            return num;
        }
        map.put(num, count );
        }

        return -1;
    }
}