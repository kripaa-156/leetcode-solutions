class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        int j = 0;
        for (int i = 0; i < n && j < m; i++) {
            if (s.charAt(j) == t.charAt(i)) {
                j++;
            }
        }
        if (j == m) return true;
        int[] left = new int[m];
        int[] right = new int[m];
        Arrays.fill(left, -1);
        Arrays.fill(right, -1);
        j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && s.charAt(i) != t.charAt(j)) {
                j++;
            }
            if (j == n) break;
            left[i] = j;
            j++;
        }
        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }
            if (j < 0) break;
            right[i] = j;
            j--;
        }
        for (int i = 0; i < m; i++) {
            int leftPos = (i == 0) ? -1 : left[i - 1];
            int rightPos = (i == m - 1) ? n : right[i + 1];
            if ((i == 0 || leftPos != -1) &&
                (i == m - 1 || rightPos != -1) &&
                leftPos + 1 < rightPos) {
                return true;
            }
        }
        return false;
    }
}