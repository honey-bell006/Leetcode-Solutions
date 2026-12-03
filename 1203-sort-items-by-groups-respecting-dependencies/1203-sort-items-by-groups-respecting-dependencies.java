import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        int totalGroups = nextGroupId;
        List<List<Integer>> itemAdj = new ArrayList<>(n);
        int[] itemInDegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        List<Set<Integer>> groupAdj = new ArrayList<>(totalGroups);
        int[] groupInDegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupAdj.add(new HashSet<>());
        }

        for (int curr = 0; curr < n; curr++) {
            int currGroup = group[curr];
            for (int prev : beforeItems.get(curr)) {
                itemAdj.get(prev).add(curr);
                itemInDegree[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup && groupAdj.get(prevGroup).add(currGroup)) {
                    groupInDegree[currGroup]++;
                }
            }
        }

        List<Integer> allGroupIds = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            allGroupIds.add(g);
        }
        List<Integer> sortedGroups = topoSort(allGroupIds, groupAdj, groupInDegree);
        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        List<List<Integer>> groupItems = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupItems.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            List<Integer> sortedInGroup = topoSortSubgraph(groupItems.get(g), itemAdj, itemInDegree);
            if (sortedInGroup.size() != groupItems.get(g).size()) {
                return new int[0];
            }
            for (int item : sortedInGroup) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Integer> nodes, List<Set<Integer>> adj, int[] inDegree) {
        Deque<Integer> queue = new ArrayDeque<>();
        for (int node : nodes) {
            if (inDegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>(nodes.size());
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (--inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }

    private List<Integer> topoSortSubgraph(List<Integer> nodes, List<List<Integer>> adj, int[] inDegree) {
        Set<Integer> allowed = new HashSet<>(nodes);
        int[] localInDegree = new int[adj.size()];
        for (int u : nodes) {
            for (int v : adj.get(u)) {
                if (allowed.contains(v)) {
                    localInDegree[v]++;
                }
            }
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int u : nodes) {
            if (localInDegree[u] == 0) {
                queue.offer(u);
            }
        }

        List<Integer> order = new ArrayList<>(nodes.size());
        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);
            for (int v : adj.get(u)) {
                if (allowed.contains(v) && --localInDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }
        return order;
    }
}