class Solution {
    int[][] directions;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        boolean[][] pacific = new boolean[heights.length][heights[0].length];
        boolean[][] atlantic = new boolean[heights.length][heights[0].length];
        Queue<Node> canPacific = new LinkedList<>();
        Queue<Node> canAtlantic = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        directions = new int[][] {{0,1},{0,-1},{1,0},{-1,0}};

        for (int i = 0; i < heights.length; i++) {
            pacific[i][0] = true;
            canPacific.offer(new Node(i, 0));
        }
        for (int i = 0; i < heights[0].length; i++) {
            pacific[0][i] = true;
            canPacific.offer(new Node(0, i));
        }

        for (int i = 0; i < heights.length; i++) {
            atlantic[i][heights[0].length - 1] = true;
            canAtlantic.offer(new Node(i, heights[0].length - 1));
        }
        for (int i = 0; i < heights[0].length; i++) {
            atlantic[heights.length - 1][i] = true;
            canAtlantic.offer(new Node(heights.length - 1, i));
        }

        bfs(heights, atlantic, canAtlantic);
        bfs(heights, pacific, canPacific);

        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if (atlantic[i][j] && pacific[i][j]) {
                    ans.add(new ArrayList<>(List.of(i, j)));
                }
            }
        }

        return ans;
    }

    private void bfs(int[][] heights, boolean[][] seen, Queue<Node> q) {
        while (!q.isEmpty()) {
            Node curr = q.poll();

            for (int[] direction : directions) {
                int x = curr.x + direction[0];
                int y = curr.y + direction[1];
                if (isValid(heights, seen, x, y) && heights[x][y] >= heights[curr.x][curr.y]) {
                    q.offer(new Node(x, y));
                    seen[x][y] = true;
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

    public Node (int x, int y) {
        this.x = x;
        this.y = y;
    }
}
