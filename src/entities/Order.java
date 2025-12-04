package entities;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entities.enums.OrderStatus;

public class Order {
    
    private Date moment;
    private OrderStatus status;

    private Client client;
    private List<Orderitem> items = new ArrayList<>();

    public Order() {

    }

    public Order(Date moment, OrderStatus status, Client client) {
        this.moment = moment;
        this.status = status;
        this.client = client;
    }

    public Date getMoment() {
        return moment;
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void addItem(Orderitem item){
        items.add(item);
    }

    public void removeItem(Orderitem item){
        items.remove(item);
    }

    public List<Orderitem> getItems() {
        return items;
    }

    public Double total(){
        Double sum = 0.0;
        for (Orderitem item : items) {
            sum += item.subTotal();
        }
        return sum;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("ORDER SUMMARY:\n");
        sb.append("Order moment: " +  moment + "\n");
        sb.append("Order status: " + status + "\n");
        sb.append("Client: " + "\n");
        sb.append(client + "\n");
        sb.append("Order items:\n");
        for (Orderitem item : items) {
            sb.append(item.getProduct().getName() + ", " + item.getPrice() + ", Quantity: " + item.getQuantity() + ", " + item.subTotal() + "\n");
        }
        sb.append("Total price: $" + total());
        return sb.toString();
    }
}
