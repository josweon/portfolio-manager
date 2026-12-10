package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.CreditCard;

public class FinanceApplication {
    public static void main(String[] args) {

        BankAccount account1 = new BankAccount("Pam", "123", 12500);
        CreditCard account2 = new CreditCard( "Gary", "456", 1500);
        Gold gold1 = new Gold(20);
        Jewelry jewelry1 = new Jewelry("Audemars Piguet", 24);
        House house1 = new House("Turks house", 500_000, 1999, 30_000, 7);

        Portfolio myPortfolio = new Portfolio("Peter Parker", "Blackrock");
        myPortfolio.add(account1);
        myPortfolio.add(account2);
        myPortfolio.add(gold1);
        myPortfolio.add(jewelry1);
        myPortfolio.add(house1);

        System.out.printf("The total of your portfolio is $%.2f", myPortfolio.getValue());

        Valuable leastValue = myPortfolio.getLeastValuable();

//
//        // try to deposit money into both accounts
//        System.out.println(account1.getValue());
//        account1.deposit(100);
//        System.out.println(account1.getValue());
////        account2.deposit(100);
    }
}
