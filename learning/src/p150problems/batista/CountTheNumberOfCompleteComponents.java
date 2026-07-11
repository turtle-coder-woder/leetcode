package p150problems.batista;

import java.util.Arrays;

public class CountTheNumberOfCompleteComponents {
    public int countCompleteComponents(int n, int[][] edges) {
        DSFU dsfu = new DSFU(n);
        for (int[] edge : edges) {
            dsfu.union(edge[0], edge[1]);
        }
        return dsfu.numberOfTotalSets();
    }

    class DSFU {
        int N;
        int[] parents;
        int[] edgesCount;
        int[] vertexSize;

        public DSFU(int n) {
            N = n;
            vertexSize = new int[n];
            Arrays.fill(vertexSize, 1);
            parents = new int[n];
            edgesCount = new int[n];
            Arrays.fill(parents, -1);
        }

        int find(int x) {
            if (parents[x] == -1) {
                return x;
            }

            int px = find(parents[x]);
            parents[x] = px;
            return px;
        }

        void union(int x, int y) {
            int px = find(x);
            int py = find(y);
            if (px != py) {
                parents[px] = py;
                edgesCount[py] += (edgesCount[px] + 1);
                vertexSize[py] += vertexSize[px];
            } else {
                edgesCount[py]++;
            }
        }

        int numberOfTotalSets() {
            int count = 0;
            for (int i = 0; i < parents.length; i++) {
                if (parents[i] == -1 && isComplete(i)) {
                    count++;
                }
            }

            return count;
        }

        boolean isComplete(int x) {
            int vertex = vertexSize[x];//getNumberOfVertexInComponent(x);
            // A complete undirected graph with v vertices has v * (v - 1) / 2 edges
            int numerator = vertex * (vertex - 1);
            if (numerator == 0) {
                return true;
            }

            int edges = edgesCount[x];
            return edges == (numerator / 2);
        }
    }
}
