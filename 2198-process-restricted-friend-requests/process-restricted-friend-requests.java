class Solution {
    private static class DSU {
        private final int[] parent;
        private final int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void unite(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) {
                return;
            }
            if (rank[ra] < rank[rb]) {
                int temp = ra;
                ra = rb;
                rb = temp;
            }
            parent[rb] = ra;
            if (rank[ra] == rank[rb]) {
                rank[ra]++;
            }
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int ru = dsu.find(requests[i][0]);
            int rv = dsu.find(requests[i][1]);

            if (ru == rv) {
                ans[i] = true;
                continue;
            }

            boolean allowed = true;
            for (int[] res : restrictions) {
                int rx = dsu.find(res[0]);
                int ry = dsu.find(res[1]);

                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    allowed = false;
                    break;
                }
            }

            if (allowed) {
                dsu.unite(ru, rv);
            }
            ans[i] = allowed;
        }

        return ans;
    }
}