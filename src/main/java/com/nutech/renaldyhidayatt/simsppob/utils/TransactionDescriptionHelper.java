package com.nutech.renaldyhidayatt.simsppob.utils;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

public class TransactionDescriptionHelper {
    private static final Map<String, String> SERVICE_DESCRIPTIONS = Map.ofEntries(
            Map.entry("ZAKAT", "Pembayaran Zakat"),
            Map.entry("QURBAN", "Pembelian Qurban"),
            Map.entry("VOUCHER_MAKANAN", "Pembelian Voucher Makanan"),
            Map.entry("VOUCHER_GAME", "Pembelian Voucher Game"),
            Map.entry("PAKET_DATA", "Pembelian Paket Data"),
            Map.entry("TV", "Langganan TV"),
            Map.entry("MUSIK", "Langganan Musik"),
            Map.entry("PGN", "Langganan PGN"),
            Map.entry("PULSA", "Isi Pulsa"),
            Map.entry("PDAM", "Pembayaran PDAM"),
            Map.entry("PLN", "Pembayaran Listrik"),
            Map.entry("PAJAK", "Pembayaran Pajak PBB"));

    public static String generateDescription(String serviceCode, String serviceName, Integer amount) {
        String baseDescription = SERVICE_DESCRIPTIONS.getOrDefault(
                serviceCode.toUpperCase(),
                "Transaksi layanan " + serviceName);

        var indonesianLocale = Locale.of("id", "ID");

        String formattedAmount = NumberFormat
                .getCurrencyInstance(indonesianLocale)
                .format(amount);

        return baseDescription + " sebesar " + formattedAmount;
    }
}