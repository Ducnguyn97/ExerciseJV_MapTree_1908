public interface Tree<E> {
    public void postOrder();
    public boolean insert(E element);
    public boolean delete(E element);
    public void preOrder();
    public boolean find(E element);

}
