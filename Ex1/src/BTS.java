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

    @Override
    public boolean delete(E element) {
        TreeNode<E> parent = null;
        TreeNode<E> current = root;
        while (current != null) {
            if(element.compareTo(current.element) <0){
                parent = current;
                current = current.left;
            }else if(element.compareTo(current.element) > 0){
                parent = current;
                current = current.right;
            }else break;
        }
        if(current == null) return false;
        if(current.left ==null){
            if(parent == null){
                root = current.right;
            }else if(element.compareTo(current.element) <0){
                parent.left = current.right;
            }else {
                parent.right = current.right;
            }
        }else{
            TreeNode<E> parentOfRight = current;
            TreeNode<E> rightMost = current.left;

            while(rightMost.right != null){
                parentOfRight = rightMost;
                rightMost = rightMost.right;
            }
            current.element = rightMost.element;
            if(parentOfRight.right == rightMost){
                parentOfRight.right = rightMost.left;
            }else{
                parentOfRight.left = rightMost.left;
            }
        }
        return true;
    }

    public void preOrder(TreeNode<E> root) {
        if(root == null) return;
        System.out.print(root.element+ " ");
        preOrder(root.left);
        preOrder(root.right);
    }
    @Override
    public void preOrder() {
        preOrder(root);
    }

    @Override
    public boolean find(E element) {
        TreeNode<E> current = root;
        while (current != null) {
            if(element.compareTo(current.element) <0){
                current = current.left;
            }else if(element.compareTo(current.element) > 0){
                current = current.right;
            }else {
                return true;
            }
        }
        return false;
    }

    protected TreeNode<E> creatNewNode(E element) {
        return new TreeNode<>(element);
    }
    protected void postOrder(TreeNode<E> root) {
        if(root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.element+ " ");
    }
    @Override
    public void postOrder(){
        postOrder(root);
    }


}
