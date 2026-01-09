public class Income extends Transaction implements Reportable{
    private String description, source, paymentMethod;
    public Income(double amount, String date,  String source, String description, String paymentMethod){
        super(amount, "Income", date);
        this.source = source;
        this.description = description;
        this.paymentMethod = paymentMethod;
    }
    @Override
    public String formatForReport(){
        return "amount : " + getAmount() + ", date: " + getDate() +", date: " + getDate() + ", source: " + source + ", description: " + description + ", payment method: " + paymentMethod;
    }
}
