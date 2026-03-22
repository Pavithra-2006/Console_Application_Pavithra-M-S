import java.util.*;
public class ATM{
    static HashMap <Integer,Account> hm=new HashMap<>();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        hm.put(001,new Account(001,001,9000));
        hm.put(002,new Account(002,002,10000));
        hm.put(003,new Account(003,003,25000));
        hm.put(004,new Account(004,004,50000));
        hm.put(005,new Account(005,005,36000));
        boolean istrue=true;
        while(istrue){
            System.out.println("Select an Option:");
            System.out.println("1) WithDraw Amount");
            System.out.println("2) Deposit amount");
            System.out.println("3) Pin Change");
            System.out.println("4) Transfer Amount");
            System.out.println("5) Need MiniStatement");
            System.out.println("6) Check Balance");
            System.out.println("7) Exit");    
            int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter the Account Number:");
                int eaccno=sc.nextInt();
                if(hm.containsKey(eaccno)){
                    System.out.println("Enter the pin");
                    int epin=sc.nextInt();
                    System.out.println("Enter the withdraw amount");
                    double eamount=sc.nextDouble();
                    hm.get(eaccno).withDraw(eaccno, epin, eamount);
                }
                else{
                    System.out.println(("Account not found"));
                }
                break;
            case 2:
                System.out.println("Enter the Account Number:");
                int uaccno=sc.nextInt();
                if(hm.containsKey(uaccno)){
                    System.out.println("Enter the pin:");
                    int upin=sc.nextInt();
                    System.out.println("Enter the deposit amount:");
                    double uamount=sc.nextDouble();
                    hm.get(uaccno).deposit(uaccno, upin, uamount);
                }
                else{
                    System.out.println("Account not found");
                }
                break;

            case 3:
                System.out.println("Enter the Account Number:");
                int ueaccno=sc.nextInt();
                if(hm.containsKey(ueaccno)){
                    System.out.println("Enter the pin:");
                    int upin=sc.nextInt();
                    System.out.println("Enter the new pin:");
                    int unewpin=sc.nextInt();
                    System.out.println("Re-Enter the new Pin:");
                    int urnewpin=sc.nextInt();
                    hm.get(ueaccno).changePin(ueaccno, upin, unewpin,urnewpin);
                }
                else{
                    System.out.println("Account not found");
                }
                break;

            case 4:
                System.out.println("Enter your account number:");
                int accno1=sc.nextInt();
                if(hm.containsKey(accno1)){
                    System.out.println("Enter the account number of the account that you want to transfer amount:");
                    int accno2=sc.nextInt();
                    if(hm.containsKey(accno2)){
                        System.out.println("Enter the pin:");
                        int pin=sc.nextInt();
                        System.out.println("Enter the amount:");
                        double amount=sc.nextDouble();
                        Account sender=hm.get(accno1);
                        Account receiver=hm.get(accno2);
                        sender.AmountTransfer(receiver, pin, amount);
                    }
                    else{
                        System.out.println("Receiver Not Found");
                    }
                }
                else{
                    System.out.println("Sender Not Found");
                    break;
                }
                break;
            
            case 5:
                System.out.println("Enter your account number:");
                int taccno=sc.nextInt();
                if(hm.containsKey(taccno)){
                    System.out.println("Enetr the pin:");
                    int tpin=sc.nextInt();
                    hm.get(taccno).GetMiniStatement(taccno, tpin);
                }
                break;

            case 6:
                System.out.println("Enter you account number:");
                int baccno=sc.nextInt();
                if(hm.containsKey(baccno)){
                    System.out.println("Enter the pin:");
                    int bpin=sc.nextInt();
                    hm.get(baccno).checkBalance(baccno,bpin);
                }
                break;

            case 7:
                istrue=false;
        }
        }
    }
}

class Account{
    private int accno;
    private int pin;
    private double balance;

    private ArrayList<String> Transactions=new ArrayList<>();


    public Account(int accno,int pin,double balance){
        this.accno=accno;
        this.pin=pin;
        this.balance=balance;
    }

    public void AddTransactions(String message){
        if(Transactions.size()==5){
            Transactions.remove(0);
        }
        Transactions.add(message);
    }


    public void GetMiniStatement(int accno,int pin){
        if(this.accno != accno || this.pin != pin){
            System.out.println("Incorrect account number or pin");
            return;
        }
        System.out.println("Account Number: " + accno);
        if(Transactions.isEmpty()){
            System.out.println("No transactions available");
            return;
        }
        for(String t : Transactions){
            System.out.println(t);
        }

    }

    public void checkBalance(int accno,int pin){
        if(this.accno==accno && this.pin==pin){
            System.out.println("Your account balance is "+balance);
        }
        else{
            System.out.println("Incorrect Account number or Pin");
        }
    }

    public void withDraw(int accno, int pin, double amount){
        if(this.accno!=accno || this.pin!=pin){
            System.out.println("Incorrect Account number or Pin");
            return;
        }
        if(balance%100 !=0){
            System.out.println("Please enter amount in multiples of 100 or 500");
            return;
        }
        if(balance >this.balance){
            System.out.println("Insufficient Balance");
            return;
        }
        else{
            this.balance=this.balance-balance;
            System.out.println("Withdrawal Successful");
            AddTransactions("Withdraw amount:"+balance+"|Available Balance"+this.balance+" on accno:"+accno);
        }
    }

    public void deposit(int accno, int pin, double balance){
        if(this.accno!=accno || this.pin!=pin){
            System.out.println("Incorrect Account number or Pin");
            return;
        }
        if(balance%100 !=0){
            System.out.println("Please enter amount in multiples of 100 or 500");
            return;
        }
        else{
            this.balance=this.balance+balance;
            System.out.println("Deposit Successful");
            AddTransactions("Deposit amount:"+balance+"|Available Balance"+this.balance+" on accno:"+accno);
        }
    }

    public void changePin(int accno, int pin, int newpin, int rnewpin){
        if(accno!=this.accno || pin!=this.pin){
            System.out.println("Incorrect accno or pin");
            return;
        }
        if(pin==this.pin && accno==this.accno){
            if(newpin==rnewpin){
                this.pin=newpin;
                System.out.println("Pin changed Successfully");
            }
            else{
                System.out.println("the re-entered new pin doesn't match the new pin - pin update Failure");
            }
        }
    }

    public void AmountTransfer(Account receiver,int pin,double amount){
        if(this.pin!=pin){
            System.out.println("Incorrect Pin");
            return;
        }
        if(amount>this.balance){
            System.out.println("Insufficient Balance");
            return;
        }

        this.balance-=amount;
        receiver.balance+=amount;
        System.out.println("Transfer successful");
        this.AddTransactions("Transferred: " + amount +" to AccNo: " + receiver.accno +" | Balance: " + this.balance);
        receiver.AddTransactions("Received: " + amount +" from AccNo: " + this.accno +" | Balance: " + receiver.balance);
    }
}