import java.util.Random;

public class Main {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(50);
        Random random = new Random();
        for (int i = 0; i < 10000; i++) {
            table.put(new MyTestingClass(random.nextInt(100000), "Data" + i), "Value" + i);
        }
        table.printBucketSizes();

        System.out.println("--- BST Test ---");
        BinarySearchTree<Integer, String> bst = new BinarySearchTree<>();
        bst.put(10, "Ten");
        bst.put(5, "Five");
        bst.put(15, "Fifteen");

        for (var elem : bst) {
            System.out.println("key is " + elem.getKey() + " and value is " + elem.getValue());
        }
    }
}