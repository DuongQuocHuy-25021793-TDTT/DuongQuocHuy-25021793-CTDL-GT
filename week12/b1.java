package week12;

import java.util.Arrays;

class advancedfloyd1 {
    static int INF = (int)1e8;
    static int[][] floyd(int[][] dist) {
        int n = dist.length;
        int[][] res = new int[n][n];

        for (int i=0; i<n; i++){
            Arrays.fill(res[i], -1);
            res[i][i]=1;
            for (int j=0; j<n; j++) {
                if (i!=j && dist[i][j] != INF) res[i][j]=j;
            }
        }
        for (int k=0; k<n; k++) {
            for (int i=0; i<n; i++) {
                for (int j=0; j<n; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF) {
                        if (dist[i][j] > dist[i][k] + dist[k][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                            res[i][j] = res[i][k];
                        }
                    }
                }
            }
        }
        return res;
    }
    static void main(String[] args) {
        int[][] m = {{0, 4, 15, 20, INF, INF},
                {INF, 0, 3, 10, INF, INF},
                {INF, INF, 0, 2, INF, 14},
                {INF, INF, INF, 0, 2, 10},
                {INF, INF, INF, INF, 0, 3},
                {INF, INF, INF, INF, INF, 0}};
        int[][] res = floyd(m);
        int n = res.length;
        for (int i=0; i<n; i++) {
            for (int j=0; j<n; j++) {
                System.out.print(res[i][j]+" ");
            }
            System.out.println();
        }
    }
}