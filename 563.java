class Solution {
    int tilt = 0;

    public int findTilt(TreeNode root) {
        calculateSum(root);
        return tilt;
    }

    public int calculateSum(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = calculateSum(root.left);
        int right = calculateSum(root.right);

        tilt += Math.abs(left - right);

        return left + right + root.val;
    }
}