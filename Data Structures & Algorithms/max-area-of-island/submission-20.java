class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        boolean[][] seen = new boolean[grid.length][grid[0].length];

        Queue<Node> q = new LinkedList<>();
        int[][] directions = new int[][] {{1,0}, {-1,0}, {0,1}, {0,-1}};
        int maxSize = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1 && !seen[i][j]) {
                    seen[i][j] = true;
                    q.add(new Node(i, j));
                    int currSize = 0;
                    while (!q.isEmpty()) {
                        Node currNode = q.poll();
                        currSize++;
                        for (int[] direction : directions) {
                            int newX = currNode.x + direction[0];
                            int newY = currNode.y + direction[1];
                            if (isValid(grid, newX, newY) && !seen[newX][newY]) {
                                q.add(new Node(newX, newY));
                                seen[newX][newY] = true;
                            }
                        }
                    }
                    maxSize = Math.max(maxSize, currSize);
                }
            }
        }
        return maxSize;
    }

    private boolean isValid(int[][] grid, int x, int y) {
        return x < grid.length && x >= 0 && y < grid[0].length && y >= 0 && grid[x][y] == 1;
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
