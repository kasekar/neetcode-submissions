class Solution {
    public int lengthOfLongestSubstring(String s) {
    
    HashSet<Character> set = new HashSet<Character>();
    int ptr1 = 0;
    int ptr2 = 0;
    int max = 0;

    while(ptr2 < s.length()){
        while(set.contains(s.charAt(ptr2))){
            set.remove(s.charAt(ptr1));
            ptr1++;
        }
        set.add(s.charAt(ptr2));
        max = Math.max(max, ptr2 - ptr1 + 1);
        ptr2++;
        }
    return max;  
    }
}
