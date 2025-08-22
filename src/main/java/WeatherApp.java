
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherApp {
    private static final String API_URL = "http://api.weatherapi.com/v1/forecast.json";

    public static void main(String[] args) {
        try {
            String apiKey = "1c649aa7a201487cb5a143223252208"; // встав сюди свій ключ
            String[] cities = {"Chisinau", "Madrid", "Kyiv", "Amsterdam"};

            System.out.printf("%-12s | %-8s | %-8s | %-8s | %-10s | %-10s%n",
                    "City", "Min(°C)", "Max(°C)", "Humidity", "Wind(kph)", "WindDir");

            for (String city : cities) {
                JSONObject forecast = getForecast(apiKey, city);

                JSONObject day = forecast.getJSONObject("forecast")
                        .getJSONArray("forecastday")
                        .getJSONObject(0)
                        .getJSONObject("day");

                double minTemp = day.getDouble("mintemp_c");
                double maxTemp = day.getDouble("maxtemp_c");
                int humidity = forecast.getJSONObject("current").getInt("humidity");
                double windKph = forecast.getJSONObject("current").getDouble("wind_kph");
                String windDir = forecast.getJSONObject("current").getString("wind_dir");

                System.out.printf("%-12s | %-8.1f | %-8.1f | %-8d | %-10.1f | %-10s%n",
                        city, minTemp, maxTemp, humidity, windKph, windDir);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JSONObject getForecast(String apiKey, String city) throws Exception {
        String urlStr = API_URL + "?key=" + apiKey + "&q=" + city + "&days=1&aqi=no&alerts=no";
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        return new JSONObject(response.toString());
    }
}
