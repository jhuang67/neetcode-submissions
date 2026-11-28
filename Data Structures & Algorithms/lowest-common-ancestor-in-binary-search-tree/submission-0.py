# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def lowestCommonAncestor(self, root: TreeNode, p: TreeNode, q: TreeNode) -> TreeNode:

        #assume p!=q & p and q exist 
        #given a root, and the fact its a bst means anything less than should be left, anything greater is on the right 

        
        #case where the node IS the value p or q (one of these values is less than the other and beneath it)
        
        #how to track that something is an ancestor? it must be greater than left, less than right
        #LCA can be <= the values 

        currNode = root

        while currNode:
            #check if ancestor? dk if this is useful
           
            #curret val is > than both values, then we should go left
            if currNode.val > max(p.val, q.val):
                currNode = currNode.left

            #< both, go right
            elif currNode.val < min(p.val, q.val):
                currNode = currNode.right


            else:
                return currNode

        


            
        