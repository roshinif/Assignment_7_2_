package controller;

import dao.CurrencyDao;

public class CurrencyController {
    private final CurrencyDao currencyDao = new CurrencyDao();

    public double convert(String from, String to, double amount) {
        double fromRate = currencyDao.getExchangeRate(from);
        double toRate = currencyDao.getExchangeRate(to);

        if (fromRate == -1 || toRate == -1) return -1;

        return amount * (toRate / fromRate);
    }

    public java.util.List<String> getAllCurrencyAbbreviations() {
        return currencyDao.getAllCurrencyAbbreviations();
    }
}
