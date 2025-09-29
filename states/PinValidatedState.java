package ATM.states;

import ATM.models.ATMCard;

public class PinValidatedState implements ATMState {
    private ATMContext atmContext;
    
    public PinValidatedState(ATMContext atmContext) {
        this.atmContext = atmContext;
        System.out.println("PIN validated successfully. Please select a transaction.");
    }
    
    @Override
    public void insertCard(ATMCard card) {
        System.out.println("Transaction in progress. Please complete current transaction.");
    }
    
    @Override
    public void enterPin(String pin) {
        System.out.println("PIN already validated. Please select a transaction.");
    }
    
    @Override
    public void selectTransaction(String transactionType) {
        atmContext.setSelectedTransactionType(transactionType);
        
        switch (transactionType.toLowerCase()) {
            case "balance":
                System.out.println("Current balance: $" + atmContext.getCurrentAccount().getBalance());
                System.out.println("Transaction completed.");
                ejectCard();
                break;
                
            case "withdraw":
                System.out.println("Please enter withdrawal amount.");
                atmContext.setState(new TransactionState(atmContext));
                break;
                
            case "deposit":
                System.out.println("Please enter deposit amount.");
                atmContext.setState(new TransactionState(atmContext));
                break;
                
            case "exit":
                ejectCard();
                break;
                
            default:
                System.out.println("Invalid selection. Please try again.");
        }
    }
    
    @Override
    public void enterAmount(double amount) {
        System.out.println("Please select a transaction first.");
    }
    
    @Override
    public void ejectCard() {
        System.out.println("Thank you for using our ATM. Card ejected.");
        atmContext.reset();
        atmContext.setState(new IdleState(atmContext));
    }
    
    @Override
    public void cancelTransaction() {
        System.out.println("Transaction cancelled. Ejecting card.");
        ejectCard();
    }

    @Override
    public void displayOptions() {
        System.out.println("Select a transaction:");
        System.out.println("1. Balance Inquiry");
        System.out.println("2. Cash Withdrawal");
        System.out.println("3. Cash Deposit");
        System.out.println("4. Cancel Transaction");
        System.out.println("5. Eject Card");
        System.out.println("0. Exit Demo");
    }
}