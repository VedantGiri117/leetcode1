class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String s : strs) {
            String anagramKey = getAnagramKey(s);
            List<String> anagrams = anagramMap.getOrDefault(anagramKey, new ArrayList<String>());
            anagrams.add(s);
            anagramMap.put(anagramKey, anagrams);
        }

        return new ArrayList<List<String>>(anagramMap.values());
    }

    private String getAnagramKey(String s) {
        char[] charArray = s.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }
}