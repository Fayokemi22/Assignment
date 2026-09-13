import java.util.Scanner;

public class CheckOutMethod {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String customerName="";
        double quantity=0;
        double unitPrice=0;
        String productName="";

        CheckOut checkOutMethod = new CheckOut();
        while (true) {
            System.out.println("What is the Customer's Name:");
              customerName = input.nextLine();
            checkOutMethod.setCustomerName(customerName);

            System.out.println("What is the product's name:");
            productName = input.nextLine();
            checkOutMethod.setProductName(productName);

            System.out.println("How many pieces ");
              quantity = input.nextDouble();
            input.nextLine();
            checkOutMethod.setQuantity(quantity);

            System.out.println("How much per unit:");
              unitPrice = input.nextDouble();
            input.nextLine();
            checkOutMethod.setUnit(unitPrice);

            System.out.println("Add more item:");
            String addItem = input.nextLine();
            if (checkOutMethod.isItem(addItem) == false) {
                break;
            }

        }
            System.out.println("Cashier's name");
            String cashierName = input.nextLine();
            checkOutMethod.setCashierName(cashierName);

            System.out.println("How much discount will he get ");
            double discount = input.nextDouble();
            input.nextLine();
            checkOutMethod.setDiscount(discount);

            System.out.println("How much does customer pay ? ");
            double paidMoney = input.nextDouble();
            input.nextLine();

            double vatRate = 0.1758;

            double subTotal = checkOutMethod.getUnit() * checkOutMethod.getQuantity();
            double vat = subTotal * vatRate;
            double total = subTotal + vat;
            double balance = paidMoney - total;


                System.out.printf("""
                            ----------------------------------------------------------------
                            SEMICOLON STORES
                            MAIN MATCH
                            LOCATION: 312, HERBERT MACAULAY WAY, SABO YABA, LAGOS.
                            TEL: 03293828343
                            DATE : 18-OCT-24 9:08:12 pm
                            Cashier : %s
                            Customer Name : %s
                            ================================================================
                                          ITEM     QTY     PRICE       TOTAL(NGN)
                            ----------------------------------------------------------------
                                          %s        %.0f      %.2f         %.2f
                            
                            -----------------------------------------------------------------
                                                           Sub Total:  %.2f
                                                           Discount:   %.2f
                                                           VAT @ 17.58%%: %.2f
                            ==================================================================
                            
                            THIS IS NOT A RECEIPT, KINDLY PAY %.2f 
                            
                            ====================================================================
                            
                            
                            How much did the customer give to you?
                            %.2f 
                            
                            
                            
                            """, cashierName, customerName, productName ,quantity, unitPrice, total,subTotal, discount, vat, subTotal, paidMoney);



        System.out.printf("""
                            ----------------------------------------------------------------
                            SEMICOLON STORES
                            MAIN MATCH
                            LOCATION: 312, HERBERT MACAULAY WAY, SABO YABA, LAGOS.
                            TEL: 03293828343
                            DATE : 18-OCT-24 9:08:12 pm
                            Cashier : %s
                            Customer Name : %s
                            ================================================================
                                          ITEM     QTY     PRICE       TOTAL(NGN)
                            ----------------------------------------------------------------
                                          %s        %.0f      %.2f         %.2f
                            
                            -----------------------------------------------------------------
                                                           Sub Total:  %.2f
                                                           Discount:   %.2f
                                                           VAT @ 17.58%%: %.2f
                            ==================================================================
                                                            Bill Total: %.2f
                                                            Discount: %.2f
                                                            Amount Paid: %.2f
                                                            Balance: %2f
                            ===================================================================
                            THANKS FOR YOUR PATRONAGE
                            ====================================================================
                            
                            """, cashierName, customerName, productName ,quantity, unitPrice, total,subTotal,total,balance, discount, vat, subTotal, paidMoney);
    }

}