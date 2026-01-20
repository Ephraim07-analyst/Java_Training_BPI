package com.bpi.training.lecture.activity;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
class InvalidAmountException extends Exception { public InvalidAmountException(String m){super(m);} }
class InsufficientFundsException extends Exception {
  private final double balance, requested; 
  public InsufficientFundsException(String m,double b,double r){super(m);balance=b;requested=r;} }
@FunctionalInterface interface BankTestOperation{void execute() throws InvalidAmountException,InsufficientFundsException;}
public class BankAccount {
 static final Logger logger=LoggerFactory.getLogger(BankAccount.class); double balance=10000;
 void deposit(double a)throws InvalidAmountException{
  logger.info("Deposit requested: ₱{}",a);
  if(a<=0){logger.error("Invalid deposit amount: ₱{}",a);throw new InvalidAmountException("Deposit amount must be positive");}
  if(a>50000)logger.warn("Large deposit: ₱{} - requires verification",a);
  balance+=a; logger.info("Deposit completed: ₱{}, New balance: ₱{}",a,balance);
 }
 void withdraw(double a)throws InvalidAmountException,InsufficientFundsException{
  logger.info("Withdrawal requested: ₱{}",a);
  if(a<0){logger.error("Invalid withdrawal amount: ₱{}",a);throw new InvalidAmountException("Amount cannot be negative");}
  if(a>balance){logger.warn("Insufficient funds: ₱{} available",balance);
    throw new InsufficientFundsException("Insufficient funds for withdrawal",balance,a);} 
  balance-=a; logger.info("Withdrawal completed: ₱{}, New balance: ₱{}",a,balance);
 }
 static void runTest(BankTestOperation op,String n){try{op.execute();}catch(Exception e){logger.error(n+" failed: "+e.getMessage());logger.error("",e);} }
 public static void main(String[]args){BankAccount acc=new BankAccount();
  runTest(()->acc.deposit(5000),"Deposit");
  runTest(()->acc.withdraw(3000),"Withdrawal");
  runTest(()->acc.deposit(-500),"Deposit");
  runTest(()->acc.withdraw(20000),"Withdrawal");
  runTest(()->acc.deposit(60000),"Deposit"); }
}
