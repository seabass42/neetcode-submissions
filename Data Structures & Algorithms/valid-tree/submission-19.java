class Solution {
    Map<Integer, List<Integer>> graph;
    Set<Integer> visited;

    public boolean validTree(int n, int[][] edges) {
        graph = new HashMap<>();
        visited = new HashSet<>();

        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        
        visited.add(0);
        if (!dfs(0, 0)) {
            return false;
        }

        return visited.size() == n;
    }

    private boolean dfs(int n, int parent) {

        for (int neighbor : graph.get(n)) {
            if (visited.contains(neighbor)) {
                if (neighbor != parent) return false; // Cycle detected
                continue;
            }
            visited.add(neighbor);
            if (!dfs(neighbor, n)) {
                return false;
            }
        }
        return true;
    }
}

// Create a graph that has key -> list of neighbors
// Start a dfs at node 0

// For each dfs pass, iterate through all neighbors
// If a neighbor is already in visited path, check if it is the same as the direct parent
// If it is the direct parent, just continue to next
// Otherwise if in visited and is not parent, return false immediately
// Finally, check that size of visited hashset == n