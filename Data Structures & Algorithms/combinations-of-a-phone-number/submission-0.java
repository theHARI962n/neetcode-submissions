// dfs+backtracking
class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        // Handle empty input
        if (digits.length() == 0) {
            return result;
        }

        String[] mapping = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        StringBuilder current = new StringBuilder();

        dfs(digits, 0, current, result, mapping);

        return result;
    }

    private void dfs(
        String digits,
        int index,
        StringBuilder current,
        List<String> result,
        String[] mapping
    ) {

        // Base case
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }

        // Get letters for the current digit
        int digit = digits.charAt(index) - '0';
        String letters = mapping[digit];

        // Explore all possible letters
        for (int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            // CHOOSE
            current.append(ch);

            // EXPLORE
            dfs(digits, index + 1, current, result, mapping);

            // UNCHOOSE (Backtracking)
            current.deleteCharAt(current.length() - 1);
        }
    }
}
