package poo.produtos;

public class Produto {
    String name;
    double price;
    int quantity;

    public double totalValueInStock(){
        return price * quantity;
    }
    public void addProducts(int quantity){
        this.quantity += quantity;
    }
    public void removeProducts(int quantity){
        this.quantity -= quantity;
    }
    public String toString(){
        return name
                +", R$"
                + String.format("%.2f", price) + ", "
                + quantity
                + " unidades, valor total em estoque: R$"
                + String.format("%.2f",totalValueInStock());
    }
}
