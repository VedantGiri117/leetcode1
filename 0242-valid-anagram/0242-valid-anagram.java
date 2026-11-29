class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()){
            return false;
        }
        
        int[] freq1 = new int[130];
        int[] freq2 = new int[130];

        for(char ch : s.toCharArray()){
            freq1[ch]++;
        }
        for(char ch : t.toCharArray()){
            freq2[ch]++;
        }
        return Arrays.equals(freq1,freq2);
    
    }
}