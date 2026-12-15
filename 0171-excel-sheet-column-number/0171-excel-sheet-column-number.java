class Solution {
    public int titleToNumber(String columnTitle) {
        int sum=0;
        int p=0;
        int n=columnTitle.length();
        for(int i=n-1;i>=0;i--){
            int temp= columnTitle.charAt(i) -'A'+1;
            sum=sum+temp*(int) Math.pow(26,p++);
        }
        return sum;
    }
}