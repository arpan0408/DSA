class Solution {
    public int firstMatchingIndex(String s) {
        return MatchIndex(s,0,s.length()-1);
    }
    protected int MatchIndex(String s, int i, int e){
        if(i>e) return -1;
        if(s.charAt(i) == s.charAt(e)) return i;
        return MatchIndex(s, ++i, --e);
    }
}