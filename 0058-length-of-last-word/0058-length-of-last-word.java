class Solution {
    public int lengthOfLastWord(String s) {
    int i = s.length() - 1;

    // Step 1: trailing spaces skip karo
    while (i >= 0 && s.charAt(i) == ' ') {
        i--;
    }

    // Step 2: aakhri word ke characters gino
    int len = 0;
    while (i >= 0 && s.charAt(i) != ' ') {
        len++;
        i--;
    }
    return len;
}
}