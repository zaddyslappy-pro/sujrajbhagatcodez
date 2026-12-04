import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign unique group IDs to ungrouped items (-1) so they don't get grouped together
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<Set<Integer>> groupGraph = new ArrayList<>();
        int[] groupInDegree = new int[m];
        for (int i = 0; i < m; i++) {
            groupGraph.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                // Edge: prev must come before curr
                itemGraph.get(prev).add(curr);
                itemInDegree[curr]++;

                int gPrev = group[prev];
                int gCurr = group[curr];
                // Add cross-group dependency once per distinct group pair
                if (gPrev != gCurr && groupGraph.get(gPrev).add(gCurr)) {
                    groupInDegree[gCurr]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemInDegree, n);
        if (itemOrder.size() < n) {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupInDegree, m);
        if (groupOrder.size() < m) {
            return new int[0];
        }

        // Bucket items in topological item order by their group
        Map<Integer, List<Integer>> groupedItems = new HashMap<>();
        for (int item : itemOrder) {
            groupedItems.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Assemble final result following topological group order
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> itemsInGroup = groupedItems.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<? extends Collection<Integer>> graph, int[] inDegree, int count) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < count; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(count);
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                if (--inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}