package model;

public class Product {

    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int Id, String Name, double  Price, int Quantity){

        this.id = Id;
        this.name = Name;
        this.price = Price;
        this.quantity = Quantity;

        if( price < 0 || quantity <0 ){
            throw new IllegalArgumentException("Price and Quantity must be positive.");
        }

    }

    public  int getId() {
        return id;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int newQuantity) {
        if(newQuantity < 0){
            throw new IllegalArgumentException ("Qty cannot be negative.");
        }
        this.quantity = newQuantity;
    }
    public String getName(){
        return name;
    }
    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if(price<0){
            throw new IllegalArgumentException("Price can not be negative. ");
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "Id: " + id + " ,Name: " + name + " ,Price: "
                + price + " ,Quantity: " + quantity;
    }

}
