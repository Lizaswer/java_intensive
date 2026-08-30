public class Main {
    public static void main(String[] args) {
        MyHashMap<String, Integer> stock = new MyHashMap<>();
        stock.put("apples", 50);
        stock.put("orange", 30);
        stock.put("pears", 20);

        System.out.println(stock);

        System.out.println(stock.get("orange"));
        System.out.println(stock.get("pears"));
        System.out.println(stock.get("apples"));

        stock.remove("pears");
        stock.remove("apples");
        stock.remove("orange");

        System.out.println(stock);
    }
}