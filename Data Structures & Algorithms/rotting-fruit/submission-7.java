class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Node> q = new LinkedList<>();
        boolean[][] seen = new boolean[grid.length][grid[0].length];
        int[][] directions = new int[][] {{0, 1}, {0,-1},{1,0},{-1,0}};
        int timeNeeded = 0;
        int freshFruitLeft = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    seen[i][j] = true;
                    q.add(new Node(i, j, 0));
                } else if (grid[i][j] == 1) {
                    freshFruitLeft++;
                }
            }
        }

        while (!q.isEmpty()) {
            Node currNode = q.poll();
            timeNeeded = Math.max(timeNeeded, currNode.time);
            if (grid[currNode.x][currNode.y] == 1) {
                freshFruitLeft--;
            }

            for (int[] direction : directions) {
                int newX = currNode.x + direction[0];
                int newY = currNode.y + direction[1];
                if (isValid(grid, seen, newX, newY)) {
                    seen[newX][newY] = true;
                    q.add(new Node(newX, newY, currNode.time + 1));
                }
            }
        }
        System.out.println(timeNeeded);
        return freshFruitLeft > 0 ? -1 : timeNeeded;
    }

    private boolean isValid(int[][] grid, boolean[][] seen, int x, int y) {
        return x < grid.length && x >= 0 && y < grid[0].length && y >= 0 && !seen[x][y] && grid[x][y] == 1;
    }
}

class Node {
    int x;
    int y;
    int time;

    public Node(int x, int y, int time) {
        this.x = x;
        this.y = y;
        this.time = time;
    }
}
