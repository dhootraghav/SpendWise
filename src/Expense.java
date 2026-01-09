public class Expense extends Transaction implements Reportable{
    private Boolean isEssential;
    private String subcategory, description, paymentMethod;
    public Expense(double amount, String date, Boolean isEssential, String subcategory, String description, String paymentMethod){
        super(amount, "Expense", date);
        this.isEssential = isEssential;
        this.subcategory = subcategory;
        this.description = description;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public String formatForReport() {
        return "amount : " +getAmount() + ",date: " + getDate() + ", is essential: " + isEssential + ", subcategory: " + subcategory + ", description: " + description + ", payment method: " + paymentMethod;
    }
}
