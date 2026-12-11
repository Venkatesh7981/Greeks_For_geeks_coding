/* Binary Tree node Structure 
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}*/

class Solution {
    int countLeaves(Node node) {
        // code here
        if(node ==null) return 0;
        if(node.left==null && node.right==null){
            return 1;
        }
        
        return countLeaves(node.left)+countLeaves(node.right);
    }
}