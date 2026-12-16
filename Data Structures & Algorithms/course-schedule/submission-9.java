class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();

        for (int[] prereq : prerequisites) {
            if (!graph.containsKey(prereq[1])) {
                graph.put(prereq[1], new ArrayList<>());
            }
            graph.get(prereq[1]).add(prereq[0]);
            indegree.put(prereq[0], indegree.getOrDefault(prereq[0], 0) + 1);
        }
        Queue<Integer> kahns = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree.getOrDefault(i, 0) == 0) {
                kahns.offer(i);
            }
        }
        int coursesTaken = 0;

        while (!kahns.isEmpty()) {
            int course = kahns.poll();
            coursesTaken++;
            if (graph.containsKey(course)) {
                for (int neighbor : graph.get(course)) {
                    indegree.put(neighbor, indegree.get(neighbor) - 1);
                    if (indegree.get(neighbor) == 0) {
                        kahns.offer(neighbor);
                    }
                }
            }
        }

        return coursesTaken == numCourses;
    } 
}

// [0, 1] 1 -> 0
// Set up graph using hash map iterating through prerequisites array
// While setting up hash map, keep track of indegrees using another hash map (course, requiredCourses [indegree])
// Set up a queue for kahn's algorithm

// Iterate from 0 to numCourses - 1, if indegree of that course is 0 (You can take it without pre reqs), add to queue

// While queue is not empty, extract node from queue, for all of its neighbors, decrement their indegree by 1
// If that neighbor's indegree is 0, add it to queue
// Keep track of # nodes passing through kahn's, return that # nodes passed == numcourses
