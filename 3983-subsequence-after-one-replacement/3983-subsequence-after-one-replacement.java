class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int withoutReplacement = 0;
        int withReplacement = 0;

        for (int j = 0; j < m; j++) {

            if (withReplacement < n &&
                s.charAt(withReplacement) == t.charAt(j)) {
                withReplacement++;
            }

            withReplacement = Math.max(
                withReplacement,
                withoutReplacement + 1
            );

            if (withoutReplacement < n &&
                s.charAt(withoutReplacement) == t.charAt(j)) {
                withoutReplacement++;
            }

            if (withReplacement >= n) return true;
        }

        return false;
    }
}