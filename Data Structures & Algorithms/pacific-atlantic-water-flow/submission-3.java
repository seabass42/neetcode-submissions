class Solution {
    int[][] directions = new int[][] {{0,1},{0,-1},{1,0},{-1,0}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pacific = new boolean[heights.length][heights[0].length];
        boolean[][] atlantic = new boolean[heights.length][heights[0].length];
        List<List<Integer>> ans = new ArrayList<>();
        Queue<Node> q = new LinkedList<>();
        Queue<Node> qAtlantic = new LinkedList<>();

        for (int i = 0; i < heights[0].length; i++) {
            pacific[0][i] = true;
            q.add(new Node(0, i));
        }

        for (int i = 0; i < heights.length; i++) {
            pacific[i][0] = true;
            q.add(new Node(i, 0));
        }

        for (int i = 0; i < heights[0].length; i++) {
            atlantic[heights.length - 1][i] = true;
            qAtlantic.add(new Node(heights.length - 1, i));
        }

        for (int i = 0; i < heights.length; i++) {
            atlantic[i][heights[0].length - 1] = true;
            qAtlantic.add(new Node(i, heights[0].length - 1));
        }

        bfs(heights, atlantic, qAtlantic);
        bfs(heights, pacific, q);

        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    ans.add(new ArrayList<>(List.of(i, j)));
                }
            }
        }
        return ans;

    }

    private void bfs(int[][] heights, boolean[][] seen, Queue<Node> q) {
        while (!q.isEmpty()) {
            Node currNode = q.poll();
            for (int[] direction : directions) {
                int newX = direction[0] + currNode.x;
                int newY = direction[1] + currNode.y;
                if (isValid(heights, seen, newX, newY) && heights[newX][newY] >= heights[currNode.x][currNode.y]) {
                    seen[newX][newY] = true;
                    q.add(new Node(newX, newY));
                }
            }
        }

    }

    private boolean isValid(int[][] heights, boolean[][] seen, int x, int y) {
        return x >= 0 && x < heights.length && y < heights[0].length && y >= 0 && !seen[x][y];
    }
}

class Node {
    int x;
    int y;

    public Node(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
