class Solution {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        int[] candidate1 = null;
        int[] candidate2 = null;

        // Step 1: Check if any node has two parents (in-degree == 2)
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            if (parent[v] != 0) {
                candidate1 = new int[]{parent[v], v}; // First incoming edge
                candidate2 = new int[]{u, v};         // Second incoming edge
                break;
            }
            parent[v] = u;
        }

        // Step 2: Initialize Union-Find to detect cycles
        int[] dsu = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dsu[i] = i;
        }

        for (int[] edge : edges) {
            // Temporarily skip candidate2 if a node has two parents
            if (candidate2 != null && edge[0] == candidate2[0] && edge[1] == candidate2[1]) {
                continue;
            }

            int rootU = find(dsu, edge[0]);
            int rootV = find(dsu, edge[1]);

            // A cycle is detected
            if (rootU == rootV) {
                if (candidate1 == null) {
                    return edge;
                }
                return candidate1;
            }

            // Union the sets
            dsu[rootV] = rootU;
        }
        return candidate2;
    }

    private int find(int[] dsu, int x) {
        if (dsu[x] != x) {
            dsu[x] = find(dsu, dsu[x]); // Path compression
        }
        return dsu[x];
    }
}
