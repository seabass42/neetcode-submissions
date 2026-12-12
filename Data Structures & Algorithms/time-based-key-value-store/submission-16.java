class TimeMap {
    Map<String, List<String[]>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!map.containsKey(key)) {
            map.put(key, new ArrayList<>());
        }
        map.get(key).add(new String[] {timestamp + "", value});
    }
    
    public String get(String key, int timestamp) {
        List<String[]> arr = map.get(key);
        if (arr == null) return "";
        int left = 0;
        int right = arr.size() - 1;
        String result = "";

        while (left <= right) {
            int mid = (right + left) / 2;
            int currTimestamp = Integer.parseInt(arr.get(mid)[0]);

            if (currTimestamp <= timestamp) {
                result = arr.get(mid)[1];
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
}
