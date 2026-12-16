class Solution {
    public void solve(char[][] board) {
        boolean[][] seen = new boolean[board.length][board[0].length];
        Queue<Node> bfs = new LinkedList<>();
        int[][] directions = new int[][] {{0,1}, {0,-1}, {1,0}, {-1, 0}};

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == 'O' && !seen[i][j]) {
                    Queue<Node> conquer = new LinkedList<>();
                    boolean borderRegion = false;

                    seen[i][j] = true;
                    bfs.offer(new Node(i, j));
                    conquer.offer(new Node(i, j));

                    while (!bfs.isEmpty()) {
                        Node curr = bfs.poll();
                        if (onBorder(board, curr.x, curr.y)) {
                            borderRegion = true;
                        }
                        for (int[] direction : directions) {
                            int newX = curr.x + direction[0];
                            int newY = curr.y + direction[1];
                            if (isValid(board, seen, newX, newY)) {
                                seen[newX][newY] = true;
                                bfs.offer(new Node(newX, newY));
                                conquer.offer(new Node(newX, newY));
                            }

                        }
                    }

                    while (!borderRegion && !conquer.isEmpty()) {
                        Node curr = conquer.poll();
                        board[curr.x][curr.y] = 'X';
                    }
                }
            }
        }
    }

    private boolean onBorder(char[][] board, int x, int y) {
        return x == 0 || x == board.length - 1 || y == 0 || y == board[0].length - 1;
    }

    private boolean isValid(char[][] board, boolean[][] seen, int x, int y) {
        return x >= 0 && x < board.length && y >= 0 && y < board[0].length && !seen[x][y] && board[x][y] == 'O';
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

// Iterate through array until we find 'O'
// if 'O' is not in visited, start BFS at that cell
// Add the cell to a queue, add all of its valid neighbors that are not in seen
// If a cell found from the queue is on the border, set a border flag to be true
// If border flag remains false, then replace with X's
// While doing first BFS, have two separate queues