class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        rows, cols = len(grid), len(grid[0])
        islands = 0 

        def explore(r,c):
            #bounds
            if r >= 0 and r < rows and c >= 0 and c < cols:
                #
                if grid[r][c] != '1':
                    return 0
                
                
                grid[r][c] = '-1'


                explore(r - 1, c)
                explore(r + 1, c)
                explore(r, c - 1)
                explore(r, c + 1)
        
        for r in range(rows):
            for c in range(cols):
                #avoid double checking land 
                if grid[r][c] == '1': 
                    islands +=1
                    explore(r, c)
        
        
        return islands