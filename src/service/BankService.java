package service;

import domain.Account;
import domain.Transaction;

import java.util.List;
import java.util.Map;

public interface BankService {
    String openAccount(String name, String email, String accountType);
    List<Account> listAccounts();
    void deposit(String accountNumber, Double amount, String note);
    void withdraw(String accountNumber, Double amount, String note);
    void transfer(String from, String to, Double amount, String note);
    List<Transaction> getStatement(String account);
    List<Account> searchAccountsByCustomerName(String q);

}

/* An interface is used to define a common contract for different banking platforms such as Console,
  Web, Mobile, or ATM. By programming against the BankService interface instead of a specific class,
  the application becomes more flexible, maintainable, and scalable, as new implementations can be
  added or existing ones can be replaced without affecting the client code. This also promotes
  loose coupling and enables polymorphism, allowing the same code to work with multiple banking
  implementations. */
