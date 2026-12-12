class Solution {
    int[] state;

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] p : prerequisites) adj.get(p[1]).add(p[0]);

        state = new int[numCourses];
        Arrays.fill(state, -1);

        for (int i = 0; i < numCourses; i++) {
            if (state[i] == -1) {
                if (!dfs(i, adj)) return false;
            }
        }
        return true;
    }

    private boolean dfs(int u, List<List<Integer>> adj) {
        state[u] = 0;
        for (int v : adj.get(u)) {
            if (state[v] == 0) return false;
            if (state[v] == -1) {
                if (!dfs(v, adj)) return false;
            }
        }
        state[u] = 1;
        return true;
    }
}