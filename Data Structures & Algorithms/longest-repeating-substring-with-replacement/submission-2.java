class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int maxFreq=0;
        int[] arr=new int[27];
        int max=0;
        int l=0;
        for(int r=0;r<n;r++){
            char c=s.charAt(r);
            arr[c-'A']++;
            maxFreq=Math.max(maxFreq,arr[c-'A']);
            int cal=(r-l+1)-maxFreq;
            if(cal>k){
                char ch=s.charAt(l);
                arr[ch-'A']--;
                l++;
            }
            max=Math.max(max,r-l+1);
        }
        return max;
    }
}
