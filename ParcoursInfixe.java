class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorder(root, res);
        return res;
    }

    private void inorder(TreeNode node, List<Integer> res) {
        if (node == null) return;
        inorder(node.left, res);    // visite le sous-arbre gauche
        res.add(node.val);          // visite le nœud courant
        inorder(node.right, res);   // visite le sous-arbre droit
    }
}
