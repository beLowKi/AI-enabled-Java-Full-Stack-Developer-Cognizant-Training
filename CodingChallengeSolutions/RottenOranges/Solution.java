import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.stream.IntStream;
import java.util.LinkedList;
import java.util.List;

public class Solution {

    public int orangesRotting(int[][] grid) {

        final int numRows = grid.length;
        final int numCols = grid[0].length;

        boolean[][] visited = new boolean[numRows][numCols];
        
        Queue<int[]> q = new LinkedList<>(

            IntStream.range(0, grid.length)
                .mapToObj(i -> List.of(i, grid[i]))
                .filter( ir -> Arrays.stream((int[])ir.get(1)).anyMatch(c -> c == 2) )
                .<int[]>flatMap(ir -> {

                    final int y = (int)ir.get(0);
                    final int[] row = (int[])ir.get(1);
                    List<int[]> rottenCells = new ArrayList<>();

                    for ( int x = 0; x < row.length; x++ ) {
                        if ( row[x] == 2 ) {
                            rottenCells.add(new int[] { x, y });
                        }
                    }

                    return rottenCells.stream();

                })
                .toList()

        );

        // No rotten oranges found
        if (q.size() <= 0) {
            return -1;
        }

        int batchSize = q.size();
        int minutes = 0;

        while (!q.isEmpty()) {

            for ( int i = 0; i < batchSize; i++ ) {
                
                int[] curr = q.poll();
                final int x = curr[0];
                final int y = curr[1];
                final int value = grid[y][x];
    
                System.out.println("Visited cell (" + x + ", " + y + ")");
    
                // Fresh oranges and empty spaces
                // discontinue the search
                if ( value == 0 ) {
                    continue;
                }
    
                // Spreading rot to adjacent oranges
                // boolean rotSpread = false;
    
                for ( int distance : List.of(-1, 1) ) {
                    
                    int adjY = y + distance;
                    int adjX = x + distance;
                    
                    // Checking vertical neighbor
                    if ( adjY >= 0 && adjY < numRows && !visited[adjY][x] && grid[adjY][x] == 1 ) {
                        // rotSpread = true;
                        visited[adjY][x] = true;
                        q.add(new int[] {x, adjY});
                    }
    
                    // Checking horizontal neighbor
                    if ( adjX >= 0 && adjX < numCols && !visited[y][adjX] && grid[y][adjX] == 1 ) {
                        // rotSpread = true;
                        visited[y][adjX] = true;
                        q.add(new int[] {adjX, y});
                    }
    
                }
            }

            minutes++;
            batchSize = q.size();

            // If rot was spread, then a minute has elapsed
            // if (rotSpread) minutes++;

        }

        // Checking that every fresh orange is visited
        for ( int row = 0; row < visited.length; row++ ) {
            for ( int col = 0; col < visited[0].length; col++ ) {
                if ( grid[row][col] == 0 ) {
                    continue;
                }

                if (!visited[row][col]) {
                    return -1;
                }
            }
        }

        return minutes;
        
    }

}
