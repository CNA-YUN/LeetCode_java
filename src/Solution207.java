import java.util.*;

public class Solution207 {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        int[] indegree = new int[numCourses];
        Arrays.fill(indegree, 0);
        for (int[] edge : prerequisites) {
            int u = edge[0];
            int v = edge[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            indegree[v]++;
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }
        int count = 0;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            count++;
            for (int v : graph.getOrDefault(u, new ArrayDeque<>())) {
                indegree[v]--;
                if (indegree[v] == 0) {
                    queue.add(v);
                }
            }

        }
        if (count != numCourses) {
            return false;
        }
        return true;
    }
}
