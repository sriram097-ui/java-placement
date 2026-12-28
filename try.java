class Try {
    public static void main(String[] args) {
        int totalAmount = 5000;
        int Quantity = 0;
        try {
            System.out.println("oder process started.");
            try {
                int price = totalAmount / Quantity;
                System.out.println("price for item :" + price);
            } catch (ArithmeticException e) {
                System.out.println("Error Quantity cannot be array.");

            }
            System.out.println("order details checked.");
            int[] orderid = {101, 102, 103};
            System.out.println("orderid:" + orderid[5]);
        } catch (Exception e) {
            System.out.println("Error : unable to process the order.");
        }
            System.out.println("Application completed");
    }
    
}
