
class Solution {

    public List<List<String>> partition(String s) {

        List<List<String>> result = new ArrayList<>();
        List<String> current = new ArrayList<>();

        dfs(s, 0, current, result);

        return result;
    }

    private void dfs(
        String s,
        int start,
        List<String> current,
        List<List<String>> result
    ) {

        // Base case: entire string partitioned
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try every possible substring
        for (int end = start; end < s.length(); end++) {

            if (isPalindrome(s, start, end)) {

                // CHOOSE
                current.add(s.substring(start, end + 1));

                // EXPLORE
                dfs(s, end + 1, current, result);

                // UNCHOOSE (Backtracking)
                current.remove(current.size() - 1);
            }
        }
    }

    private boolean isPalindrome(
        String s,
        int left,
        int right
    ) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
