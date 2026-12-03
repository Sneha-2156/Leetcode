class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];
        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph[prev].add(i);
                itemIndegree[i]++;
                if (group[i] != group[prev]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }
        List<Integer> sortedItems = topoSort(itemGraph, itemIndegree);
        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree);
        if (sortedItems.size() != n || sortedGroups.size() != m) {
            return new int[0];
        }
        List<Integer>[] groupItems = new ArrayList[m];
        for (int i = 0; i < m; i++) {
            groupItems[i] = new ArrayList<>();
        }
        for (int item : sortedItems) {
            groupItems[group[item]].add(item);
        }
        List<Integer> result = new ArrayList<>();
        for (int g : sortedGroups) {
            result.addAll(groupItems[g]);
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
    private List<Integer> topoSort(List<Integer>[] graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);
            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return result;
    }
}