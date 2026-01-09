import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

public class AccountManager {
    public static void main(String[] args) throws Exception {
        ArrayList<Transaction> transactions = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("\nWelcome to SpendWise!\n");
        while(true){
            char type='I';
            System.out.println("\nMenu : \n1. Add Transaction\n2. View Transaction\n3. Delete Transaction\n4. Exit");
            System.out.print("\nPlease enter your choice: \n> ");
            int choice = sc.nextInt();
            while(true && choice!=4){
                System.out.print("\nIncome/Expense (I/E): \n> ");
                type = sc.next().charAt(0);
                if(type != 'I' && type != 'i' && type != 'E' && type != 'e'){
                    System.out.println("\nInvalid type! Try again :(");
                }
                else{
                    break;
                }
            }
            
            File incomeFile = new File("income.txt");
            File expenseFile = new File("expense.txt");
            switch(choice) {
                case 1:
                    if(type == 'I' || type == 'i'){
                        FileWriter fw_income = new FileWriter(incomeFile, true);
                        System.out.print("\nEnter the details of income to be added: \n\nAmount : ");
                        double amount = sc.nextDouble();
                        System.out.print("\nDate (DD-MM-YYYY) : ");
                        String date = sc.next();
                        System.out.print("\nEnter source : ");
                        String source = sc.next();
                        System.out.print("\nEnter description : ");
                        String description = sc.next();
                        System.out.print("\nEnter payment method : ");
                        sc.nextLine();
                        String paymentMethod = sc.nextLine();
                        System.out.println("\nAdding income...");
                        Income income = new Income(amount, date, source, description, paymentMethod);
                        transactions.add(income);
                        fw_income.write(income.formatForReport() + "\n");    
                        fw_income.close();
                    }
                    else{
                        FileWriter fw_expense = new FileWriter(expenseFile, true);
                        System.out.print("\nEnter the details of expense to be added: \n\nAmount : ");
                        double amount = sc.nextDouble();
                        System.out.print("\nDate (DD-MM-YYYY) : ");
                        String date = sc.next();
                        System.out.print("\nIs it essential? (yes/no) : ");
                        String ans = sc.next();
                        Boolean isEssential = ans.equalsIgnoreCase("yes")? true : false;
                        System.out.print("\nEnter the category : ");
                        String subcategory = sc.next();
                        System.out.print("\nEnter the description : ");
                        String description = sc.next();
                        System.out.print("\nEnter the payment method : ");
                        sc.nextLine();
                        String paymentMethod = sc.nextLine();
                        System.out.print("\nAdding expense...");
                        Expense expense = new Expense(amount, date, isEssential, subcategory, description, paymentMethod);
                        transactions.add(expense);
                        fw_expense.write(expense.formatForReport() + "\n"); 
                        fw_expense.close();
                    }
                break;

                case 2:
                    if(type == 'I' || type == 'i'){
                        System.out.println("Income Report: \n");
                        try(BufferedReader br = new BufferedReader(new FileReader(incomeFile))){
                            String line;
                            while((line = br.readLine())!=null){
                                System.out.println(line);
                            }
                        }
                    }
                    else{
                        System.out.println("Expense Report: \n");
                        try(BufferedReader br = new BufferedReader(new FileReader(expenseFile))){
                            String line;
                            while((line = br.readLine())!=null){
                                System.out.println(line);
                            }
                        }
                    }
                break;

                case 3:
                    if(type == 'I' || type == 'i'){
                        System.out.println("Transactions: \n");
                        BufferedReader br = new BufferedReader(new FileReader(incomeFile));
                        FileWriter fw_income = new FileWriter("income_copy.txt",true);
                        String line;
                        int i=0;
                        while((line = br.readLine()) != null){
                            System.out.println(++i+ ". "+line);
                        }
                        BufferedReader br_copy = new BufferedReader(new FileReader(incomeFile));
                        System.out.println("\nWhich transaction do you want to delete? \n > ");
                        int transactionIndex = sc.nextInt();
                        System.out.println("Deleting transaction...");
                        for(int j=1;j<=i && (line=br_copy.readLine())!=null;j++){
                            if(j==transactionIndex){
                                continue;
                            }
                            fw_income.write(line+"\n");
                        }
                        fw_income.close();
                        Files.copy(Paths.get("income_copy.txt"), Paths.get("income.txt"),StandardCopyOption.REPLACE_EXISTING);
                        Files.delete(Paths.get("income_copy.txt"));
                        br_copy.close();
                        br.close();
                    }
                    else{
                        System.out.println("Transactions: ");
                        BufferedReader br = new BufferedReader(new FileReader(expenseFile));
                        FileWriter fw_expense = new FileWriter("expense_copy.txt",true);
                        String line;
                        int i=0;
                        while((line = br.readLine()) != null){
                            System.out.println(++i+". "+line);
                        }
                        BufferedReader br_copy = new BufferedReader(new FileReader(expenseFile));
                        System.out.println("\nWhich transaction do you want to delete? ");
                        int transactionIndex = sc.nextInt();
                        System.out.println("Deleting transaction...");
                        for(int j=1;j<=i && (line=br_copy.readLine())!=null;j++){
                            if(j==transactionIndex){
                                continue;
                            }
                            fw_expense.write(line+"\n");
                        }
                        fw_expense.close();
                        Files.copy(Paths.get("expense_copy.txt"), Paths.get("expense.txt"),StandardCopyOption.REPLACE_EXISTING);
                        Files.delete(Paths.get("expense_copy.txt"));
                        br_copy.close();
                        br.close();
                    }
                break;

                case 4:
                    System.out.println("Exiting SpendWise... Goodbye!");
                    sc.close();
                    System.exit(0);
                break;
            
                default:
                    System.out.println("Invalid choice! Try again :(");
            }
        }
    }
}   