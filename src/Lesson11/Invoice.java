package Lesson11;

class Invoice {
    private String customerName;
    private double amount;
    public Invoice(String customerName, double amount) {
        this.customerName = customerName;
        this.amount = amount;
    }
    @Override
    public String toString() {
        return "Invoice [customerName: " + customerName + ", amount:" + amount + "]";
    }

}
