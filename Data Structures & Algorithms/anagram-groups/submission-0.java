class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       HashMap<String, List<String>> mp = new HashMap<>();

        for (String x : strs) {
            char[] arr = x.toCharArray();
            Arrays.sort(arr);

            String word = new String(arr);

            mp.putIfAbsent(word, new ArrayList<>());
            mp.get(word).add(x);
        }

        List<List<String>> ans = new ArrayList<>();

        for (List<String> x : mp.values()) {
            ans.add(x);
        }

        return ans;  
    }
}
