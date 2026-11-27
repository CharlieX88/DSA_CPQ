class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] parent = new int[n + 1];
        int[] rank = new int[n + 1];

        // Initialize each node as its own parent
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        // Process each edge in order
        for (int[] edge : edges) {
            if (!union(edge[0], edge[1], parent, rank)) {
                return edge;
            }
        }

        return new int[0];
    }

    private int find(int node, int[] parent) {
        if (parent[node] != node) {
            // Path compression
            parent[node] = find(parent[node], parent);
        }
        return parent[node];
    }

    private boolean union(int u, int v, int[] parent, int[] rank) {
        int rootU = find(u, parent);
        int rootV = find(v, parent);

        // If both nodes share the same root, adding this edge creates a cycle
        if (rootU == rootV) {
            return false;
        }

        // Union by rank to keep the tree flat
        if (rank[rootU] > rank[rootV]) {
            parent[rootV] = rootU;
        } else if (rank[rootU] < rank[rootV]) {
            parent[rootU] = rootV;
        } else {
            parent[rootV] = rootU;
            rank[rootU]++;
        }

        return true;
    }
}
