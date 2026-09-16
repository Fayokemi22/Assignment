import java.util.Scanner;
import java.util.ArrayList;

public class CheckOut {

   private ArrayList<String> list =new ArrayList<>()  ;
   private ArrayList<Double> listInt = new ArrayList<>()  ;
    private String productName;
    private double productPrice;
    private double quantity;
    private String customerName;
    private double unit;
    private double discount;
    private String cashierName;



     public CheckOut(){}

    public CheckOut(String productName, double productPrice, double quantity, String customerName, double unit, double discount,String cashierName) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.customerName = customerName;
        this.unit = unit;
        this.discount = discount;
        this.cashierName = cashierName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
        list.add(productName);
    }
    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
        listInt.add(productPrice);
    }
    public void setQuantity(double quantity) {
        this.quantity = quantity;
        listInt.add(quantity);
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
        list.add(customerName);
    }
    public void setUnit(double unit) {
        this.unit = unit;
        listInt.add(unit);
    }

    public void setDiscount(double discount) {
        this.discount = discount;
        listInt.add(discount);
    }

    public void setCashierName(String cashierName) {
        this.cashierName = cashierName;
        list.add(cashierName);
    }

    public String getProductName() {
        return productName;

    }

    public boolean isItem(String addMoreItems) {
        return addMoreItems.equalsIgnoreCase("yes");

    }

    public double getProductPrice() {
         return  productPrice;
    }
    public double getUnit() {
        return unit;
    }

    public double getQuantity() {
        return quantity;
    }


public String getCustomerName() {
    return customerName;

}
public double getDiscount(){
         return discount;
}
    }