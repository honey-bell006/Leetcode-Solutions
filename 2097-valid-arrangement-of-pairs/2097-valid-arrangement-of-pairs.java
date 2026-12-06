import java.util.*;

class Solution {
    private Map<Integer, Deque<Integer>> adj = new HashMap<>();
    private List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> outDeg = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        int start = pairs[0][0];
        for (int u : outDeg.keySet()) {
            if (outDeg.get(u) - inDeg.getOrDefault(u, 0) == 1) {
                start = u;
                break;
            }
        }

        dfs(start);
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < path.size() - 1; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }

    private void dfs(int u) {
        Deque<Integer> nexts = adj.get(u);
        while (nexts != null && !nexts.isEmpty()) {
            int v = nexts.pollFirst();
            dfs(v);
        }
        path.add(u);
    }
}