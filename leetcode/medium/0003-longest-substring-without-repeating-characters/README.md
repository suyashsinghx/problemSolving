# Longest Substring Without Repeating Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s`, find the length of the  **longest**   **substring**  without duplicate characters.

 

Original
Java
 **Example 1:** 

```
Input:String s = "abcabcbb";Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.

```

 **Example 2:** 

```
Input:String s = "bbbbb";Output: 1
Explanation: The answer is "b", with the length of 1.

```

 **Example 3:** 

```
Input:String s = "pwwkew";Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.

```

 

 **Constraints:** 

- 0 <= s.length <= 105
- s consists of English letters, digits, symbols and spaces.

## Solution

**Language:** Java  
**Runtime:** 38 ms (beats 83.86%)  
**Memory:** 47.3 MB (beats 60.85%)  
**Submitted:** 2026-12-12T01:27:53.170Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/longest-substring-without-repeating-characters/)