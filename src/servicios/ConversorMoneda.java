package servicios;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.http.HttpRequest;
import java.net.http.HttpClient;
import java.net.http.HttpResponse;
import java.net.URI;

public class ConversorMoneda {
    private static final String API_KEY = "94f57b825d3e5c48ee0bfa94";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public double hacerConversion(String monedaOrigen, String monedaDestino){
        monedaOrigen = monedaOrigen.toUpperCase();
        monedaDestino = monedaDestino.toUpperCase();

        String url = BASE_URL + API_KEY + "/pair/" + monedaOrigen + "/" + monedaDestino;

        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            double tasa = json.get("conversion_rate").getAsDouble();
            return tasa;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return -1.0;
        }

    }


}
