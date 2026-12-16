class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);

        int longStreak = 0;
        for (int num : set) {
            if (!set.contains(num - 1)) {          // sirf streak ke start pe
                int cur = num;
                int streak = 1;
                while (set.contains(cur + 1)) {
                    cur++;
                    streak++;
                }
                longStreak = Math.max(longStreak, streak);
            }
        }
        return longStreak;
    }
}