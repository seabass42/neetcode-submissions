/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return node;
        Queue<Node> q = new LinkedList<>();
        Set<Node> seen = new HashSet<>();
        Map<Node, Node> map = new HashMap<>();

        q.add(node);
        seen.add(node);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            if (!map.containsKey(curr)) {
                map.put(curr, new Node(node.val));
            }
            Node currClone = map.get(curr);
           // System.out.println("Cloning " + curr.val);

            for (Node neighbor : curr.neighbors) {
                if (!map.containsKey(neighbor)) {
                    map.put(neighbor, new Node(neighbor.val));
                }
                // Adding clone neighbor to new clone's list
                currClone.neighbors.add(map.get(neighbor));
               // System.out.println("Adding " + neighbor.val + " as a neighbor to " + currClone.val);
                if (!seen.contains(neighbor)) {
                    q.offer(neighbor);
                    seen.add(neighbor);
                }
            }
        }
        //for (Node test : cloneGraph.neighbors) {
                //System.out.println(test.val + " is a neighbor of " + //cloneGraph.val);
           // }
        return map.get(node);
    }
}