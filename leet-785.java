import java.util.List;

class Solution {
    public boolean isBipartite(List<List<Integer>> graph) {
        int n = graph.size();
        int[] color = new int[n];
        for (int i = 0; i < n; i++) {
            color[i] = -1;
        }

        for (int i = 0; i < n; i++) {
            if (color[i] == -1 && !dfs(i, 0, color, graph))
                return false;
        }
        return true;
    }

    private boolean dfs(int node, int c, int[] color, List<List<Integer>> graph) {
        color[node] = c;
        for (int nei : graph.get(node)) {
            if (color[nei] == -1) {
                if (!dfs(nei, 1 - c, color, graph)) return false;
            } else if (color[nei] == color[node]) {
                return false;
            }
        }
        return true;
    }
}

