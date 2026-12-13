class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder();
        for (String str : strs) {
            encoded.append(str.length() + ",");
        }
        encoded.append("#");
        for (String str : strs) {
            encoded.append(str);
        }
        System.out.println(encoded);
        return new String(encoded);
    }

    public List<String> decode(String str) {
        StringBuilder helper = new StringBuilder();
        int i = 0;
        List<Integer> strSizes = new ArrayList<>();
        List<String> ans = new ArrayList<>();

        while (str.charAt(i) != '#') {
            if (str.charAt(i) == ',') {
                strSizes.add(Integer.parseInt(new String(helper)));
                helper = new StringBuilder();
            } else {
                helper.append(str.charAt(i));
            }
            i++;
        }
        int sizeIndex = 0;
        i++;
        for (int j = 0; j < strSizes.size(); j++) {
            ans.add(str.substring(i, i + strSizes.get(j)));
            i += strSizes.get(j);
        }
        return ans;
    }
}
