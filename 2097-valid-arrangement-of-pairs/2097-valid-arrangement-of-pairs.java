import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;
        Map<Integer, Deque<Integer>> graph = new HashMap<>(m);
        Map<Integer, Integer> netDegree = new HashMap<>(m);

        // Step 1: Build adjacency list and track (outDegree - inDegree)
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            netDegree.put(u, netDegree.getOrDefault(u, 0) + 1);
            netDegree.put(v, netDegree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Identify the starting node
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : netDegree.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // Step 3: Iterative Hierholzer's algorithm to find the Eulerian path
        Deque<Integer> stack = new ArrayDeque<>();
        int[] reversedPath = new int[m + 1];
        int pathIdx = 0;

        stack.push(startNode);
        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = graph.get(curr);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                reversedPath[pathIdx++] = stack.pop();
            }
        }

        // Step 4: Convert reversed node sequence back into directed pairs
        int[][] result = new int[m][2];
        for (int i = 0; i < m; i++) {
            result[i][0] = reversedPath[m - i];
            result[i][1] = reversedPath[m - i - 1];
        }

        return result;
    }
}