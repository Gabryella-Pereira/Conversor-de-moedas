package org.example;
import com.google.gson.Gson;

public class Conversor {

    public static Response parseRates(String json) {
        Gson gson = new Gson();
        return gson.fromJson(json, Response.class);
    }
    public static double convert(double amount, String from, String to) throws Exception {
        String json = ConsumoApi.getRates(from);
        Response rates = parseRates(json);
        Double rate = rates.getConversion_rates().get(to);
        if (rate == null) {
            throw new IllegalArgumentException("Moeda não encontrada: " + to);

        }
        return amount * rate;
    }

}