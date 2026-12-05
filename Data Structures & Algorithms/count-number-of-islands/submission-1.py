class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        seen = set()
        rows, cols = len(grid), len(grid[0])
        islands = 0 

        #directions = {(-1, 0), (1, 0), (0, 1), (0, -1)}

        def explore(r,c):
            #return if 0
            if r >= 0 and r < rows and c >= 0 and c < cols:
                if (r,c) in seen:
                    return 0

                
                
                if grid[r][c] == '0':
                    return 0
                
                seen.add((r,c))

                
                explore(r - 1, c)
                explore (r + 1, c)
                explore (r, c - 1)
                explore (r, c + 1)
        
        for r in range(rows):
            for c in range(cols):
                #avoid double checking land 
                if grid[r][c] == '1' and (r, c) not in seen: 
                    islands +=1
                    explore(r, c)
        
        
        return islands