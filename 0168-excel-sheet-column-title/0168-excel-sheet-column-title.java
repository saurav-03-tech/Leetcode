class Solution {
    public String convertToTitle(int columnNumber) {
        String ans = "";
        for (int i = columnNumber; i > 0; i = columnNumber) {
            int temp = (columnNumber - 1) % 26;
            char ch = (char) ('A' + temp);
            ans = ch + ans;
            columnNumber = (columnNumber - 1) / 26;
        }
        return ans;
    }
}