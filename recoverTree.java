class Solution {
    public void recoverTree(TreeNode root) {
        List<TreeNode> lst = new ArrayList<>();
        inorder(root, lst);
        
        TreeNode wrong1 = null;
        TreeNode wrong2 = null;
        TreeNode prev = null;
        for (TreeNode node : lst) {
            if (prev != null && prev.val > node.val) {
                if (wrong1 == null) {
                    wrong1 = prev;
                }
                wrong2 = node;
            }
            prev = node;
        }
        
        // Swap the values
        int temp = wrong1.val;
        wrong1.val = wrong2.val;
        wrong2.val = temp;
    }
    
    private void inorder(TreeNode node, List<TreeNode> lst) {
        if (node == null) {
            return;
        }
        inorder(node.left, lst);
        lst.add(node);
        inorder(node.right, lst);
    }
}
