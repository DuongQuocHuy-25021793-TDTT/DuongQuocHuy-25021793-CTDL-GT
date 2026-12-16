package week13;
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {
    private static final int[] DR = {-1, -1, -1,  0, 0,  1, 1, 1};
    private static final int[] DC = {-1,  0,  1, -1, 1, -1, 0, 1};

    public static int connectedCell(List<List<Integer>> matrix) {
        if (matrix == null || matrix.isEmpty() || matrix.get(0).isEmpty()) {
            return 0;
        }

        int n = matrix.size();
        int m = matrix.get(0).size();
        boolean[][] visited = new boolean[n][m];
        int maxRegion = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (matrix.get(r).get(c) == 1 && !visited[r][c]) {
                    int regionSize = dfs(matrix, visited, r, c, n, m);
                    maxRegion = Math.max(maxRegion, regionSize);
                }
            }
        }

        return maxRegion;
    }

    private static int dfs(List<List<Integer>> matrix, boolean[][] visited, int r, int c, int n, int m) {
        visited[r][c] = true;
        int count = 1;

        for (int i = 0; i < 8; i++) {
            int nr = r + DR[i];
            int nc = c + DC[i];

            if (nr >= 0 && nr < n && nc >= 0 && nc < m
                    && !visited[nr][nc]
                    && matrix.get(nr).get(nc) == 1) {
                count += dfs(matrix, visited, nr, nc, n, m);
            }
        }

        return count;
    }
}

class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}