import java.util.*;

public class small_str {
    static class DSU {
        int[] parent;
        int[] size;

        DSU(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return;

            if (size[rootA] < size[rootB]) {
                parent[rootA] = rootB;
                size[rootB] += size[rootA];
            } else {
                parent[rootB] = rootA;
                size[rootA] += size[rootB];
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        if (n <= 1 || pairs == null || pairs.isEmpty()) {
            return s;
        }

        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> indexGroups = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            indexGroups.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] result = new char[n];
        char[] chars = s.toCharArray();

        for (List<Integer> indices : indexGroups.values()) {
            int k = indices.size();
            char[] groupChars = new char[k];
            for (int i = 0; i < k; i++) {
                groupChars[i] = chars[indices.get(i)];
            }
            Arrays.sort(groupChars);
            for (int i = 0; i < k; i++) {
                result[indices.get(i)] = groupChars[i];
            }
        }

        return new String(result);
    }

}
