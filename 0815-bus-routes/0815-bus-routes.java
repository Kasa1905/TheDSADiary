class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) return 0;
        Map<Integer, Set<Integer>> busMap = new HashMap<>();
        Map<Integer, Set<Integer>> routeMap = new HashMap<>();
        for (int i = 0; i < routes.length; i++) {
            for (int stop : routes[i]) {
                busMap.computeIfAbsent(stop, k -> new HashSet<>()).add(i);
                routeMap.computeIfAbsent(i, k -> new HashSet<>()).add(stop);
            }
        }

        Set<Integer> visStops = new HashSet<>(), visRoutes = new HashSet<>();
        Queue<int[]> q = new LinkedList<>(); // {stop, buses taken}
        for (int route : busMap.getOrDefault(source, Set.of())) {
            for (int stop : routeMap.get(route)) {
                if (visStops.add(stop)) {
                    q.add(new int[]{stop, 1});
                }
            }
            visRoutes.add(route);
        }

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int stop = cur[0], cnt = cur[1];

            if (stop == target) return cnt;
            for (int route : busMap.get(stop)) {
                if (visRoutes.contains(route)) continue;
                for (int next : routeMap.get(route)) {
                    if (visStops.add(next)) {
                        q.add(new int[]{next, cnt + 1});
                    }
                }
                visRoutes.add(route);
            }
        }

        return -1;
    }
}