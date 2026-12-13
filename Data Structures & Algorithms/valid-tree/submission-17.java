class Solution {
    Map<Integer, List<Integer>> graph;
    Set<Integer> visited;

    public boolean validTree(int n, int[][] edges) {
        graph = new HashMap<>();

        // Set up graph
        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        // Connect edges in graph
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        visited = new HashSet<>();
        visited.add(0);
        System.out.println("Node 0 added");
        if (!dfs(0, 0)) {
            return false;
        }

        System.out.println("Testing all nodes visited with size " + visited.size());
        return visited.size() == n;
    }

    private boolean dfs(int i, int root) {
        // DFS through the whole tree, check for cycle
        for (int neighbor : graph.get(i)) {
            if (visited.contains(neighbor)) {
                if (neighbor == root) continue;
                return false;
            }
            visited.add(neighbor);
            if (!dfs(neighbor, i)) {
                return false;
            }
        }
        return true;
    }
}
