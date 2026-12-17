public class Product {
    private int id;
    private String Name;
    private String Category;
    private double Price;
    private static int idGenerator = 1;
    public Product(){
        id = idGenerator;
    }
}
