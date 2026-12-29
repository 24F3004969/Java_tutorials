ArrayList<Integer[]> dfsFindAllPath(int[][] grid, int src, int dist) {
    boolean[] visited = new boolean[grid.length];
    ArrayList<Integer[]> path = new ArrayList<>();
    Stack<Integer> stack = new Stack<>();
    int[] visitedNeighboursCount = new int[grid.length];
    stack.push(src);
    visited[src] = true;
    int node;
    while (!stack.isEmpty()) {
        node = stack.peek();
        int[] neighbours = grid[node];
        int flag = 0;
        int found = 0;
        for (int i = visitedNeighboursCount[node]; i < neighbours.length; i++) {
            var nv = neighbours[i];
            visitedNeighboursCount[node]++;
            if (!visited[nv]) {
                if (nv == dist) {
                    stack.push(nv);
                    path.add(stack.toArray(new Integer[]{}));
                    stack.pop();
                    found = 1;
                } else {
                    visited[nv] = true;
                    stack.push(nv);
                    flag = 1;
                }
                break;
            }
        }
        if (flag == 0 && found == 0) {
            var t = stack.pop();
            visited[t] = false;
            visitedNeighboursCount[t] = 0;
        }
    }
    return path;
}


void main() {
    int[][] grid = {
            {1, 2, 4},    // 0
            {0, 2},       // 1
            {0, 1},       // 2
            {4, 5, 6},    // 3 → 4, 5, 6
            {0, 3},       // 4
            {3, 6, 7, 8}, // 5
            {3, 5},       // 6 → 3, 5
            {5, 8},       // 7
            {5, 7, 9},    // 8
            {8}           // 9
    };

    IO.println(dfsFindAllPath(grid, 0, 8));
}
