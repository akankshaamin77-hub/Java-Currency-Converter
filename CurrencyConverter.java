
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.regex.*;

public class CurrencyConverter {

    public CurrencyConverter() {
        System.out.println("Live Currency Converter Initialized!");
    }

    // Convert using the live exchange rate API
    public double convert(double amount, String from, String to) {

        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Please enter a valid amount.");
        }

        if (!from.matches("INR|USD|EUR|GBP") ||
            !to.matches("INR|USD|EUR|GBP")) {
            throw new IllegalArgumentException("Unsupported currency.");
        }

        if (from.equals(to)) {
            return amount;
        }

        HttpURLConnection connection = null;

        try {
            String apiUrl =
                "https://api.frankfurter.dev/v2/rate/"
                + from + "/" + to;

            URL url = new URL(apiUrl);

            connection =
                (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);

            int status = connection.getResponseCode();

            if (status != 200) {
                throw new IOException("API request failed: " + status);
            }

            StringBuilder response = new StringBuilder();

            try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                    connection.getInputStream(),
                    StandardCharsets.UTF_8
                ))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }

            Pattern pattern = Pattern.compile(
                "\"rate\"\\s*:\\s*([0-9]+(?:\\.[0-9]+)?(?:[eE][+-]?[0-9]+)?)"
            );

            Matcher matcher =
                pattern.matcher(response.toString());

            if (!matcher.find()) {
                throw new IOException("Exchange rate not found.");
            }

            double rate = Double.parseDouble(matcher.group(1));

            return amount * rate;

        } catch (Exception e) {

            throw new RuntimeException(
                "Unable to get live exchange rates. Check your internet connection and try again."
            );

        } finally {

            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    // Original methods retained for Main.java
    public double inrToUsd(double amount) {
        return convert(amount, "INR", "USD");
    }

    public double usdToInr(double amount) {
        return convert(amount, "USD", "INR");
    }

    public double inrToEur(double amount) {
        return convert(amount, "INR", "EUR");
    }

    public double eurToInr(double amount) {
        return convert(amount, "EUR", "INR");
    }

    public double inrToGbp(double amount) {
        return convert(amount, "INR", "GBP");
    }
}
