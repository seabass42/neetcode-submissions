class Solution {
    public void solve(char[][] board) {
        boolean[][] seen = new boolean[board.length][board[0].length];
        Queue<Node> q = new LinkedList<>();
        int[][] directions = new int[][] {{0, 1}, {0,-1}, {1,0}, {-1, 0}};

        for (int i = 0; i < board.length; i++) {
            for (int j = 0 ; j < board[0].length; j++) {
                if (board[i][j] == 'O' && !seen[i][j]) {
                    boolean isRegion = true;
                    Queue<Node> toInvade = new LinkedList<>();
                    q.add(new Node(i, j));
                    toInvade.add(new Node(i,j));
                    
                    while (!q.isEmpty()) {
                        Node currNode = q.poll();
                        if (onOutskirt(board, currNode.x, currNode.y)) {
                            isRegion = false;
                        }

                        for (int[] direction : directions) {
                            int newX = direction[0] + currNode.x;
                            int newY = direction[1] + currNode.y;
                            if (isValid(board, seen, newX, newY)) {
                                q.add(new Node(newX, newY));
                                toInvade.add(new Node(newX, newY));
                                seen[newX][newY] = true;
                            }
                        }
                    }

                    while (isRegion && !toInvade.isEmpty()) {
                        Node currNode = toInvade.poll();
                        board[currNode.x][currNode.y] = 'X';
                    }
                }
            }
        }
    }

    private boolean isValid(char[][] board, boolean[][] seen, int x, int y) {
        return x >= 0 && x < board.length && y >= 0 && y < board[0].length && !seen[x][y] && board[x][y] == 'O';
        }

    private boolean onOutskirt(char[][] board, int x, int y) {
        return x == 0 || x == board.length - 1 || y == 0 || y == board[0].length - 1;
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
