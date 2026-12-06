class Solution {
    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Stack<Integer>> graph = new HashMap<>();
        HashMap<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.putIfAbsent(u, new Stack<>());
            graph.get(u).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Step 2: Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> path = new ArrayList<>();

        st.push(start);

        while (!st.isEmpty()) {

            int node = st.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                st.push(graph.get(node).pop());

            } else {

                path.add(st.pop());
            }
        }

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
