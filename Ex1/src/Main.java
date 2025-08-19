
public class Main {
    public static void main(String[] args) {
        BTS<Integer> bt = new BTS<>();
        bt.insert(27);
        bt.insert(14);
        bt.insert(35);
        bt.insert(10);
        bt.insert(19);
        bt.insert(31);
        bt.insert(42);
        bt.delete(42);
        System.out.println("postorder (sorted): ");
        bt.postOrder();
        System.out.println("preorder (sorted): ");
        bt.preOrder();
        System.out.println(bt.find(50));
    }
}