class Solution {
    private int[] parent;
    private int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int m = requests.length;
        boolean[] result = new boolean[m];

        for (int j = 0; j < m; j++) {
            int rootU = find(requests[j][0]);
            int rootV = find(requests[j][1]);

            if (rootU == rootV) {
                result[j] = true;
                continue;
            }

            boolean canMerge = true;
            for (int[] res : restrictions) {
                int rootX = find(res[0]);
                int rootY = find(res[1]);

                if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                    canMerge = false;
                    break;
                }
            }

            if (canMerge) {
                union(rootU, rootV);
                result[j] = true;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int rootX, int rootY) {
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}