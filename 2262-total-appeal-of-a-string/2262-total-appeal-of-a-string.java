class Solution {
public long appealSum(String s) {
        return vishwa(s);
}
public long vishwa(String s) {
        int n=s.length();
        int[]last=new int[26];
        Arrays.fill(last, -1);
        long appeal=0;
        long ans=0;
        for (int i=0;i<n;i++){
        int ch=s.charAt(i)-'a';
        appeal+=i-last[ch];
        ans+= appeal;
        last[ch]=i;
        }
        return ans;
    }
}
