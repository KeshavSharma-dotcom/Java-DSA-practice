private int[] parent;

private int find(int x) {
    if (parent[x] != x) {
        parent[x] = find(parent[x]); // Path compression
    }
    return parent[x];
}

private void union(int x, int y) {
    int rootX = find(x);
    int rootY = find(y);
    if (rootX != rootY) {
        parent[rootX] = rootY;
    }
}

public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
    parent = new int[n];
    for (int i = 0; i < n; i++) {
        parent[i] = i;
    }

    boolean[] result = new boolean[requests.length];

    for (int i = 0; i < requests.length; i++) {
        int rootU = find(requests[i][0]);
        int rootV = find(requests[i][1]);

        if (rootU == rootV) {
            result[i] = true;
            continue;
        }

        boolean canBeFriends = true;
        for (int[] res : restrictions) {
            int rootX = find(res[0]);
            int rootY = find(res[1]);

            // Check if merging rootU and rootV unites restricted groups rootX and rootY
            if ((rootX == rootU && rootY == rootV) || (rootX == rootV && rootY == rootU)) {
                canBeFriends = false;
                break;
            }
        }

        if (canBeFriends) {
            result[i] = true;
            union(rootU, rootV);
        }
    }

    return result;
}

void main() {
    int n = 5;
    int[][] restrictions = {{0, 1}, {1, 2}, {2, 3}};
    int[][] requests = {{0, 4}, {1, 2}, {3, 1}, {3, 4}};
    System.out.println(Arrays.toString(friendRequests(n,restrictions,requests)));
}
