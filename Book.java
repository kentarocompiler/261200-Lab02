//680610848 Apiwit Autchariinsee
public class Book {
    String title;
    String author;
    double price;

    public Book(){
        this("Unknown title", "Unknown author", 0.0);
    }


    public Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        if(price > 0) {
            this.price = price;
        }
    }

    public String getDetails(){
        return "Title: " + this.title +  "\n" +
                "Author: " + this.author + "\n" +
                "Price: " + this.price;
    }

    public void updatePrice(double newPrice){
        if(newPrice > 0) {
            this.price = newPrice;
        }
    }

    public void applyDiscount(double discount){
        if (discount <= 0.0 || discount >= 100.0) {
            System.out.println("Invalid discount percentage");
            return;
        }

        double discountAmount = (this.price * discount) / 100;
        this.price = this.price - discountAmount;

        System.out.println("Applied discount: " + discount + "%");
        System.out.println("Updated price: " + this.price);

    }
}
