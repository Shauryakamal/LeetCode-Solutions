class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hashSet = new HashSet<>();
        for(int num : nums){
            hashSet.add(num);
        }
        int longStreak = 0;
        for(int num : hashSet){
            if(!hashSet.contains(num -1)){
                int currentNum = num;
                int currentStreak = 1;
                while(hashSet.contains(currentNum + 1)){
                    currentNum++;
                    currentStreak += 1;
                }
                longStreak = Math.max(longStreak, currentStreak);
            }
        }
        return longStreak;
        
    }
}