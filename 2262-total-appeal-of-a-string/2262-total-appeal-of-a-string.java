class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];
        Arrays.fill(last, -1);

        int n = s.length();
        long ans = 0;
        for(int i=0; i<n; i++){
            int count = s.charAt(i) - 'a';
            long starts = i - last[count];
            long ends = n - i;
            ans += starts * ends;
            last[count] = i;
        }

        return ans;

    }
}