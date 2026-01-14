package com.alkewallet.service;

import com.alkewallet.model.Account;
import com.alkewallet.model.Currency;

public interface WalletService {

    void deposit(Account account, double amount);

    void withdraw(Account account, double amount);

    void convertCurrency(Account account, Currency newCurrency);
}
