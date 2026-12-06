import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> netDegree = new HashMap<>(); // outDegree - inDegree

        // 1. Build adjacency list and compute net degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            netDegree.put(u, netDegree.getOrDefault(u, 0) + 1);
            netDegree.put(v, netDegree.getOrDefault(v, 0) - 1);
        }

        // 2. Find start node: look for outDegree - inDegree == 1, default to first pair's start
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netDegree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // 3. Hierholzer's algorithm using an explicit stack
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reverse post-order path and convert nodes back into directed pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}