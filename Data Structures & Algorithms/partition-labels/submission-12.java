class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> map = new HashMap<>();
        Set<Character> currentChars = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        int currSubstring = 0;

        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            currentChars.add(s.charAt(i));
            map.put(s.charAt(i), map.get(s.charAt(i)) - 1);
            currSubstring++;
            if (map.get(s.charAt(i)) == 0) {
                currentChars.remove(s.charAt(i));
                map.remove(s.charAt(i));
            }

            if (currentChars.isEmpty()) {
                ans.add(currSubstring);
                currSubstring = 0;

            }
        }

        return ans;
    }
}

// Hash map to count all frequencies
// Hash set to keep track of which distinct letters we have in our substring
// Once the hashset is empty, start a new substring
// Every time we come across a character, decrement its frequency by 1
// If its frequency is now 0, remove it from the map and the set