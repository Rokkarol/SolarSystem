package org.example.model;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HorizonsService {

    private static final String BASE_URL = "https://ssd.jpl.nasa.gov/api/horizons.api";

    public VectorResult getHorizonsData(int id, String date) throws Exception {
        String startStr = date + "T00:00:00";
        String stopStr = date + "T00:01:00";

        String url = BASE_URL +
                "?format=json" +
                "&COMMAND='" + id + "'" +
                "&EPHEM_TYPE='VECTORS'" +
                "&CENTER='500@10'" +
                "&START_TIME='" + startStr + "'" +
                "&STOP_TIME='" + stopStr + "'" +
                "&STEP_SIZE='1%20m'";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        Pattern p = Pattern.compile("X\\s*=\\s*([\\-0-9.E+]+)\\s*Y\\s*=\\s*([\\-0-9.E+]+)\\s*Z\\s*=\\s*([\\-0-9.E+]+)");
        Matcher m = p.matcher(body);

        if (!m.find()) return null;

        double x = Double.parseDouble(m.group(1));
        double y = Double.parseDouble(m.group(2));
        double z = Double.parseDouble(m.group(3));

        return new VectorResult(id, x, y, z);
    }
}
