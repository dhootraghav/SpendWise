public class Transaction {
    private double amount;
    private String category, date;
    Transaction(double amount, String category, String data){
        this.amount = amount;
        this.category = category;
        this.date = date;
    }
    double getAmount(){
        return amount;
    }
    String getDate(){
        return date;
    }
    String getCategory(){
        return category;
    }
}
