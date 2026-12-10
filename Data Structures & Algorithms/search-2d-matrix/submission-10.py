class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        rows = len(matrix)
        cols = len(matrix[0])

        start = 0
        end = rows * cols

        while start < end:
            mid = (start + end) //2
            
            row = mid // cols
            col = (mid % cols)
            print (mid, row, col)

            if matrix[row][col] == target:
                return True
            elif matrix[row][col] < target:
                start = mid + 1
            else:
                end = mid
        
        return False