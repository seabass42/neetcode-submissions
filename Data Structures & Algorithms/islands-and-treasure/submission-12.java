class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<Node> q = new LinkedList<>();
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        int[][] directions = new int[][] {{0,1},{0,-1},{1,0},{-1,0}};

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    seen[i][j] = true;
                    q.offer(new Node(i,j,0));
                }
            }
        }

        while (!q.isEmpty()) {
            Node currNode = q.poll();
            grid[currNode.x][currNode.y] = Math.min(grid[currNode.x][currNode.y], currNode.steps);

            for (int[] direction : directions) {
                int newX = currNode.x + direction[0];
                int newY = currNode.y + direction[1];
                if (isValid(grid, seen, newX, newY)) {
                    q.offer(new Node(newX, newY, currNode.steps + 1));
                    seen[newX][newY] = true;
                }
            }
        }
    }

    private boolean isValid(int[][] grid, boolean[][] seen, int x, int y) {
        return x < grid.length && x >= 0 && y < grid[0].length && y >= 0 && !seen[x][y] && grid[x][y] > 0;
    }
}

class Node {
    int x;
    int y;
    int steps;

    public Node(int x, int y, int steps) {
        this.x = x;
        this.y = y;
        this.steps = steps;
    }
}
