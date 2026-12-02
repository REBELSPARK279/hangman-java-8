package code.net.rebelspark.hangman_client.game_logic.client;
import code.net.rebelspark.hangman_client.game_logic.server.offline.OFFLINE_WORDLIST;
import code.net.rebelspark.hangman_client.init.file_readers.WordStatsReader;
import code.net.rebelspark.hangman_client.util.CONSTANTS;
import code.net.rebelspark.hangman_client.util.Obfuscation;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WordStats {
    public static void roundLost(String word, int lives) {
        WordStatsReader.WORD_STATS.get(word)[1]++;
        WordStatsReader.WORD_STATS.get(word)[2] += (6 - lives);
        updateFile();
    }

    public static void roundWon(String word, int lives) {
        WordStatsReader.WORD_STATS.get(word)[0]++;
        WordStatsReader.WORD_STATS.get(word)[2] += (6 - lives);
        updateFile();
    }

    private static void updateFile() {
        StringBuilder builder = new StringBuilder("Word Stats\n");
        for (String word: OFFLINE_WORDLIST.OFFINE_WORDLIST) {
            builder.append("\"").append(word).append("\": <").append(WordStatsReader.WORD_STATS.get(word)[0]).append("-").append(WordStatsReader.WORD_STATS.get(word)[1]).append("-")
                    .append(WordStatsReader.WORD_STATS.get(word)[2]).append(">,\n");
        }
        try {
            Files.write(Paths.get(CONSTANTS.USER_WORD_STATS_PATH.toString(), "user_stats.HANGMAN"), Obfuscation.obfuscate(builder.toString()).getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}