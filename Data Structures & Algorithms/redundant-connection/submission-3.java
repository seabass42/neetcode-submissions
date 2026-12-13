class Solution {
    Map<Integer, Set<Integer>> graph;
    Set<Integer> visited;

    public int[] findRedundantConnection(int[][] edges) {   
        graph = new HashMap<>();
        for (int i = 1; i <= edges.length; i++) {
            graph.put(i, new HashSet<>());
            System.out.println("Neighbor set for " + i)
;        }

        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }
        int index = edges.length - 1;
        visited = new HashSet<>();
        while (index >= 0) {
            int vertice1 = edges[index][0];
            int vertice2 = edges[index][1];

            graph.get(vertice1).remove(vertice2);
            graph.get(vertice2).remove(vertice1);
            visited.add(1);
            if (isConnected(1, 1) && visited.size() == edges.length) {
                // This is the useless edge, removing it worked
                return new int[] {vertice1, vertice2};
            }
            index--;
            // Fails, not the useless edge so add it back
            graph.get(vertice1).add(vertice2);
            graph.get(vertice2).add(vertice1);
            visited = new HashSet<>();
        }

        return new int[0];
    }

    private boolean isConnected(int i, int parent) {

        for (int neighbor : graph.get(i)) {
            if (visited.contains(neighbor)) {
                if (neighbor != parent) {
                    return false;
                }
                continue;
            }

            visited.add(neighbor);
            if (!isConnected(neighbor, i)) {
                return false;
            }
        }
        return true;
    }
}
