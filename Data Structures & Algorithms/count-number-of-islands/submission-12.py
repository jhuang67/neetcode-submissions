class Solution:
    def numIslands(self, grid: List[List[str]]) -> int:
        rows, cols = len(grid), len(grid[0])
        islands = 0 
        land = []

        #seen = set()
        def explore(r,c):
            #bounds
                #case: water/seen
                if grid[r][c] != '1':
                    return 0

                land.append((r,c))
                #mark as seen 
                grid[r][c] = '-1'

                while land:
                    row, col = land.pop()
                    directions = {(0, -1), (0, 1), (1, 0), (-1, 0)}

                    for dr, dc in directions:
                        r, c = row + dr, col + dc 
                        
                        #bounds check
                        if r >= 0 and r < rows and c >= 0 and c < cols:
                            # is land, and not seen (would be -1 )
                            if grid[r][c] == '1': # and not in visited
                                land.append((r, c))
                                # mark cell as visited
                                grid[r][c] = '-1'

                

        for r in range(rows):
            for c in range(cols):
                #land found, and not seen already 
                if grid[r][c] == '1': #and (r,c) not in visit: 
                    land.append((r, c))
                    explore(r, c)
                    islands += 1
        
        
        return islands