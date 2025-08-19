public class TreeNode<E> {
    protected E element;
    protected TreeNode<E> left;
    protected TreeNode<E> right;

    protected TreeNode() {};

    public TreeNode(E element) {
        this.element = element;
    }

}
