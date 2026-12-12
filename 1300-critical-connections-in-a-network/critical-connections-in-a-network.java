class Solution {
    public void dfs(int node, int parent, List<List<Integer>> graph, boolean[] visited, int[] currTime, int[] insTime,
            int[] lowInsTimeOfAdj, List<List<Integer>> ans) {
        lowInsTimeOfAdj[node] = insTime[node] = currTime[0];
        visited[node] = true;
        for (int curr : graph.get(node)) {
            if (!visited[curr]) {
                currTime[0]++;
                dfs(curr, node, graph, visited, currTime, insTime, lowInsTimeOfAdj, ans);
                lowInsTimeOfAdj[node] = Math.min(lowInsTimeOfAdj[node], lowInsTimeOfAdj[curr]);
                System.out.println(lowInsTimeOfAdj[curr] + " " + insTime[node]);
                if (lowInsTimeOfAdj[curr] > insTime[node]) {
                    ans.add(new ArrayList(Arrays.asList(node, curr)));
                    System.out.println(node + " " + curr);
                }
            } else if (curr != parent) {
                lowInsTimeOfAdj[node] = Math.min(lowInsTimeOfAdj[node], insTime[curr]);
            }
        }
    }

    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        int[] lowInsTimeOfAdj = new int[n];
        int[] insTime = new int[n];
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] visited = new boolean[n];
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (List<Integer> edge : connections) {
            graph.get(edge.get(0)).add(edge.get(1));
            graph.get(edge.get(1)).add(edge.get(0));
        }
        int[] currTime = new int[1];
        currTime[0] = 1;
        for (int i = 0; i < n; i++) {
            if (!visited[i])
                dfs(i, i, graph, visited, currTime, insTime, lowInsTimeOfAdj, ans);
        }
        return ans;
    }
}