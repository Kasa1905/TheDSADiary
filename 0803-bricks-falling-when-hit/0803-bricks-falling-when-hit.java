class Solution {
    int m, n;
    int[] parent;
    int[] size;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
  
    public int[] hitBricks(int[][] grid, int[][] hits){
        m = grid.length;
        n = grid[0].length;

        int[][] copy = new int[m][n];
        for (int i = 0; i < m; i++){
            copy[i] = grid[i].clone();
        }

        int TOP = m * n;  
        parent = new int[m * n + 1];
        size = new int[m * n + 1];

        for(int i = 0; i <= m * n; i++){
            parent[i] = i;
            size[i] = 1;
        }
        
        
        for(int it[] : hits){
            copy[it[0]][it[1]] = 0;
        }

        
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(copy[i][j] == 0){    
                    continue;    
                }

                if(i == 0){
                    union(id(i, j), TOP); 
                }

                if(i > 0 && copy[i - 1][j] == 1){
                    union(id(i, j), id(i - 1, j));  
                }

                if(j > 0 && copy[i][j - 1] == 1){
                    union(id(i, j), id(i, j - 1));  
                }
            }
        }

        int[] res = new int[hits.length];

        for(int k = hits.length - 1; k >= 0; k--){
            int r = hits[k][0];
            int c = hits[k][1];

            if(grid[r][c] == 0){
                res[k] = 0;
                continue;
            }

            int before = size[find(TOP)];
            copy[r][c] = 1;
            int curr = id(r, c);
            if(r == 0){
                union(curr, TOP);
            }

            for(int i = 0; i < 4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr >= 0 && nr < m && nc >= 0 && nc < n && copy[nr][nc] == 1){
                    union(curr, id(nr, nc));
                }
            }

            int after = size[find(TOP)];
            res[k] = Math.max(0, (after - before - 1)); 
        }
        return res;
    }
    public int id(int i, int j){
        return i * n + j;
    }

    public int find(int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y){
        int px = find(x);
        int py = find(y);

        if(px == py){
            return;
        }
        if(size[py] > size[px]){
            int temp = px;
            px = py;
            py = temp;
        }
        size[px] += size[py];
        parent[py] = px;
        return;
    }
}