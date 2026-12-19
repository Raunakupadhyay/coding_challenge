class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int ans=0;
        int[] vel=nums;
        for(int i=0;i<vel.length;i++){
            if(set.contains(vel[i])){
                ans++;
            }
            else{
                set.add(vel[i]);
            }
        }
        return ans;
    }
}