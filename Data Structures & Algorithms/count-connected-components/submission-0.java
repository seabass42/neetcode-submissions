class Solution {
    Map<Integer, List<Integer>> graph;
    Set<Integer> seen;
    public int countComponents(int n, int[][] edges) {
        int components = 0;
        graph = new HashMap<>();
        seen = new HashSet<>();
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        for (int i = 0; i < n; i++) {
            if (!seen.contains(i)) {
                seen.add(i);
                dfs(i);
                components++;
            }
        }
        return components;
    }

    private void dfs(int i) {

        for (int neighbor : graph.get(i)) {
            if (!seen.contains(neighbor)) {
                seen.add(neighbor);
                dfs(neighbor);
            }
        }
    }
}
