class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();

        // Build graph / indegrees
        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new HashSet<>());
            indegree.put(i, 0);
        }
        // Add the neighbors and inc indegrees
        for (int[] prereq : prerequisites) {
            graph.get(prereq[0]).add(prereq[1]); 
            indegree.put(prereq[1], indegree.get(prereq[1]) + 1);
        }

        Queue<Integer> kahn = new LinkedList<>();
        // Find those with 0 indegree
        for (int i = 0; i < numCourses; i++) {
            if (indegree.get(i) == 0) {
                kahn.add(i);
            }
        }

        List<Integer> possiblePath = new ArrayList<>();
        while (!kahn.isEmpty()) { // Kahn's Algorithm
            // Add new int as a possible path to classes
            int curr = kahn.poll();
            possiblePath.add(curr);

            // Decrement neighbor indegrees, add to queue if now 0
            for (int neighbor : graph.get(curr)) {
                indegree.put(neighbor, indegree.get(neighbor) - 1);

                if (indegree.get(neighbor) == 0) {
                    kahn.add(neighbor);
                }
            }
        }

        if (possiblePath.size() == numCourses) {
            // Logic to convert to int[] and return it
            int[] ans = new int[numCourses];
            int possiblePathIndex = possiblePath.size() - 1;
            for (int i = 0; i < numCourses; i++) {
                ans[i] = possiblePath.get(possiblePathIndex--);
            }
            return ans;
        }
        return new int[0];
    }
}
