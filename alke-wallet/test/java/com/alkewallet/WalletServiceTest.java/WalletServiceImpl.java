package com.alkewallet.service;

import com.alkewallet.model.Account;
import com.alkewallet.model.Currency;

public class WalletServiceImpl implements WalletService {

    @Override
    public void deposit(Account account, double amount) {
        account.deposit(amount);
    }

    @Override
    public void withdraw(Account account, double amount) {
        account.withdraw(amount);
    }

    @Override
    public void convertCurrency(Account account, Currency newCurrency) {
        account.setCurrency(newCurrency);
    }
}
