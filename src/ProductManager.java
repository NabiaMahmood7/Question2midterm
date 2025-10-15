public class ProductManager {
    public void showProducts() {
        System.out.println("Showing products...");
        
    }
    public double calculateDiscount(double price, double discountPercent) {
    // Calculates discounted price based on the given percentage
    return price - (price * discountPercent / 100);
}

}
