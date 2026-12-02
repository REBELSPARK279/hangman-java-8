package code.net.rebelspark.hangman_client.networking;

import code.net.rebelspark.hangman_client.util.CONSTANTS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GithubVersionChecker {

    private static final String API_URL =
            "https://api.github.com/repos/REBELSPARK279/hangman-java-8/releases?per_page=1";

    public static String getLatestVersion() throws IOException {
        HttpURLConnection connection =
                (HttpURLConnection) new URL(API_URL).openConnection();

        connection.setRequestProperty("User-Agent", "Hangman-2.0");
        connection.setRequestProperty("Accept", "application/vnd.github+json");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        try {
            if (connection.getResponseCode() != 200) {
                throw new IOException("GitHub HTTP " + connection.getResponseCode());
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

            Matcher matcher = Pattern
                    .compile("\"tag_name\"\\s*:\\s*\"([^\"]+)\"")
                    .matcher(response.toString());

            if (!matcher.find()) {
                throw new IOException("No release version found");
            }
            CONSTANTS.NEWEST_VERISON = matcher.group(1);
            return matcher.group(1);

        } finally {
            connection.disconnect();
        }
    }
}
