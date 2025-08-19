public class BTS<E extends Comparable<E>> extends AbstractTree<E> {
    protected TreeNode<E> root;
    protected int size = 0;
    public BTS() {}

    public BTS(E[] object){
        for( int i = 0; i < object.length; i++ ){
            insert(object[i]);
        }
    }
    @Override
    public boolean insert(E element) {
        if (root == null) {
            root = creatNewNode(element);
        }else {
            TreeNode<E> parent =null;
            TreeNode<E> current = root;
            while (current != null) {
                if(element.compareTo(current.element) <0){
                    parent = current;
                    current = current.left;
                }else if(element.compareTo(current.element) > 0){
                    parent = current;
                    current = current.right;
                }else{
                    return false;
                }
            }
            if(element.compareTo(parent.element) <0){
                parent.left = creatNewNode(element);
            }else {
                parent.right = creatNewNode(element);
            }
        }
        size++;
        return false;
    }
    protected TreeNode<E> creatNewNode(E element) {
        return new TreeNode<>(element);
    }
    protected void postOrder(TreeNode<E> root) {
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.element+ "");
    }
    @Override
    public void postOrder(){
        postOrder(root);
    }
}
