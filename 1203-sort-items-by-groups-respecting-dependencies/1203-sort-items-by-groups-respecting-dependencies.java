import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Give every ungrouped item (-1) its own unique group ID
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // 2. Build item graph and group graph
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        int[] groupIndegree = new int[totalGroups];
        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 3. Topologically sort groups and items independently
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, totalGroups);
        if (groupOrder.isEmpty()) return new int[0];

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.isEmpty()) return new int[0];

        // 4. Group the sorted items while preserving their relative topological order
        List<List<Integer>> groupedItems = new ArrayList<>(totalGroups);
        for (int i = 0; i < totalGroups; i++) {
            groupedItems.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // 5. Concatenate buckets according to the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : groupedItems.get(grp)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int count) {
        List<Integer> order = new ArrayList<>(count);
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                if (--indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == count ? order : Collections.emptyList();
    }
}