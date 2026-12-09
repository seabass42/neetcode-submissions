class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        System.out.println("hat is " + convertToKey("hat"));

        for (String str : strs) {
            String key = convertToKey(str);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
        }
        map.forEach((key, value) -> {
            List<String> curr = new ArrayList<>();
            for (String str : value) {
                curr.add(str);
            }
            ans.add(curr);
        });
        return ans;
    }

    String convertToKey(String str) {
        int[] alphabet = new int[26];
        StringBuilder key = new StringBuilder();
        for (char c : str.toCharArray()) {
            alphabet[c - 'a']++;
        }
        for (int i = 0; i < alphabet.length; i++) {
            while (alphabet[i] > 0) {
                key.append(i + 'a');
                alphabet[i]--;
            }
        }
        return new String(key);
    }
}
