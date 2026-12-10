//680610745 Thitichaya Pongsri

public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
        if (price > 0){
            this.price = price;
    }
}
    public  String getDetails() {
        return  "Title: " + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price: " +this.price+ "\n";
    }
    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.0 || discountPercent >= 100.0){
            System.out.println("Invalid discount percentage. Must be greater than 0.00 and less than 100.00.");
            return;
        }
        this.price = this.price * (1.0 - (discountPercent / 100.0));
        System.out.println("Applied " + discountPercent + "% discount. New price: " + this.price);
    }
}

