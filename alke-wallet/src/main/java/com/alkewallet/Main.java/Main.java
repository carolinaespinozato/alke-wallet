package com.alkewallet;

import com.alkewallet.model.*;
import com.alkewallet.service.*;

public class Main {

    public static void main(String[] args) {

        Account account = new Account(1000, Currency.USD);
        WalletService walletService = new WalletServiceImpl();

        walletService.deposit(account, 500);
        walletService.withdraw(account, 200);
        walletService.convertCurrency(account, Currency.EUR);

        System.out.println("Saldo final: " + account.getBalance());
        System.out.println("Moneda actual: " + account.getCurrency());
    }
}
