import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

public class Solution2097 {
    public int[][] validArrangement(int[][] pairs) {
        // 1.建立邻接表
        HashMap<Integer, Deque<Integer>> graph = new HashMap<>();
        // 统计顶点的出度与入度的差值
        HashMap<Integer, Integer> degree = new HashMap<>();
        for (int[] edge : pairs) {
            int u = edge[0];
            int v = edge[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }
        // 2.寻找起点
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }
        // 3.Hierholzer算法
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int u = stack.peek();
            if (graph.containsKey(u) && !graph.get(u).isEmpty()) {
                int v = graph.get(u).removeLast();
                stack.push(v);
            } else {
                path.add(stack.pop());
            }
        }
        Collections.reverse(path);
        // 4.顶点序列转变为边序列
        int[][] ans = new int[pairs.length][2];
        for (int i = 0; i < ans.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }
        return ans;
    }
}
