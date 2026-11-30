class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int pu = find(parent, u);
            int pv = find(parent, v);
            boolean valid = true;
            if (pu != pv) {
                for (int[] r : restrictions) {
                    int x = find(parent, r[0]);
                    int y = find(parent, r[1]);
                    if ((pu == x && pv == y) || (pu == y && pv == x)) {
                        valid = false;
                        break;
                    }
                }
            }
            result[i] = valid;
            if (valid) {
                parent[pu] = pv;
            }
        }
        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}