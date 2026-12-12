class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        Map<Character, Integer> h = new HashMap<>();
        int l = 0; int r=0; int maxLen =0;
        int n = s.length();

        while(r<n){

            char ch = s.charAt(r);

            if(h.containsKey(ch)){
                //toh left ko aage badhado - by jo duplicate elem mila hai uski last pos +1 se
                 // Math.max isliye taaki 'l' kabhi piche na jaye
                l = Math.max(l, h.get(ch) +1);
            }
            
            h.put(ch, r);

            maxLen = Math.max(maxLen, r-l+1);

            r++;

        }

        return maxLen;

    }
}