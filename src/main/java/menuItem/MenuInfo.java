package menuItem;

public class MenuInfo {
    public static void main(String[] args) {
        MenuItem obj1 = new Coffee("Espresso ", 50);

        MenuItem obj2 = new Snack("Croissant ", 250);

        obj1.serve();
        obj2.serve();

        MenuItem.PriceInfo priceInfo1 = obj1.new PriceInfo();
        priceInfo1.showPrice();


        MenuItem.PriceInfo priceInfo2 = obj2.new PriceInfo();
        priceInfo2.showPrice();


        double total = obj1.getPrice() + obj2.getPrice();
        System.out.println("Total: " + total);

    }
}
