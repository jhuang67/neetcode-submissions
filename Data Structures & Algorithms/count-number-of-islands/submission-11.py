class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        rows, cols = len(grid), len(grid[0])
        islands = 0 

        def explore(r,c):
            #bounds
            if r >= 0 and r < rows and c >= 0 and c < cols:
                #case: water/seen
                if grid[r][c] != '1':
                    return 0
                
                #mark as seen 
                grid[r][c] = '-1'

                #recursively check the 4 directions
                explore(r - 1, c)
                explore(r + 1, c)
                explore(r, c - 1)
                explore(r, c + 1)

        for r in range(rows):
            for c in range(cols):
                #land found
                if grid[r][c] == '1': 
                    islands +=1
                    explore(r, c)
        
        
        return islands