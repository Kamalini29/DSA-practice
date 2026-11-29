    
import java.util.*;
public class restricked {


    static class DSU {
        int[] parent;
        int[] size;
        List<Set<Integer>> banned;

        DSU(int n, int[][] restrictions) {
            parent = new int[n];
            size = new int[n];
            banned = new ArrayList<>(n);

            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
                banned.add(new HashSet<>());
            }

            for (int[] r : restrictions) {
                int x = r[0], y = r[1];
                banned.get(x).add(y);
                banned.get(y).add(x);
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean canUnion(int u, int v) {
            int rootU = find(u);
            int rootV = find(v);

            if (rootU == rootV) {
                return true;
            }

            Set<Integer> bannedU = banned.get(rootU);
            Set<Integer> bannedV = banned.get(rootV);

            // Check if any person banned from rootU's component is already in rootV's component
            for (int person : bannedU) {
                if (find(person) == rootV) {
                    return false;
                }
            }

            // Check if any person banned from rootV's component is already in rootU's component
            for (int person : bannedV) {
                if (find(person) == rootU) {
                    return false;
                }
            }

            // Union by size: attach smaller component under larger component
            if (size[rootU] < size[rootV]) {
                int temp = rootU;
                rootU = rootV;
                rootV = temp;
            }

            parent[rootV] = rootU;
            size[rootU] += size[rootV];

            // Merge banned sets into the new root
            banned.get(rootU).addAll(banned.get(rootV));
            banned.get(rootV).clear();

            return true;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n, restrictions);
        boolean[] result = new boolean[requests.length];

        for (int j = 0; j < requests.length; j++) {
            result[j] = dsu.canUnion(requests[j][0], requests[j][1]);
        }

        return result;
    }
}

