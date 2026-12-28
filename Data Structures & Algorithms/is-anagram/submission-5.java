class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int[] seen=new int[127];
        int[] not=new int[127];
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            char c2=t.charAt(i);
            seen[c]++;
            not[c2]++;
        }
        return Arrays.equals(seen, not);
    }
}
