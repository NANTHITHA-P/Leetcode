class Solution {
    public int nthUglyNumber(int n) {
        int dp[] = new int[n];
        int p2=0,p3=0,p5=0;
        dp[0] = 1;
        for(int i=1;i<n;i++){
            int a = dp[p2] * 2;
            int b = dp[p3] * 3;
            int c = dp[p5] * 5;
            int next = Math.min(Math.min(a,b),c);
            dp[i] = next;
            if(next == a) p2++;
            if(next == b) p3++;
            if(next == c) p5++;
        }
        return dp[n-1];
    }
}