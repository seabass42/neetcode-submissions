/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> map = new HashMap<>();
        // Link originals to clones
        Node curr = head;
        Node dummy = new Node(-1);

        while (curr != null) {
            Node clone = new Node(curr.val);
            map.put(curr, clone);
            curr = curr.next;
        }
        curr = head;
        dummy.next = map.get(head);
        while (curr != null) {
            map.get(curr).next = map.getOrDefault(curr.next, null);
            map.get(curr).random = map.getOrDefault(curr.random, null);
            curr = curr.next;
        }
        return dummy.next;
    }
}
