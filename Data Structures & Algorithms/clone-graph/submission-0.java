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
        Map<Node, Node> copiesCache = new HashMap<>();

        return cloneGraph(node, copiesCache);
    }

    public Node cloneGraph(Node source, Map<Node, Node> copies) {
        if (source == null) {
            return null;
        }

        Node copy = copies.get(source);
        if (copy != null) {
            return copy;
        }

        copy = new Node(source.val);
        copies.put(source, copy);

        for (Node neighbor : source.neighbors) {
            copy.neighbors.add(cloneGraph(neighbor, copies));
        }

        return copy;
    }
}