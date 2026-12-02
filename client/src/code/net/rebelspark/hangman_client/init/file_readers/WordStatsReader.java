package code.net.rebelspark.hangman_client.init.file_readers;

import code.net.rebelspark.hangman_client.game_logic.server.offline.OFFLINE_WORDLIST;
import code.net.rebelspark.hangman_client.util.CONSTANTS;
import code.net.rebelspark.hangman_client.util.Obfuscation;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;

public class WordStatsReader {

    public static final HashMap<String, int[]> WORD_STATS = new HashMap<>();
    private static String read;
    private static final Path statsFilepath = Paths.get(CONSTANTS.USER_WORD_STATS_PATH.toString(), "user_stats.HANGMAN");

    public static void init() {
        try {
            Files.createDirectories(CONSTANTS.USER_WORD_STATS_PATH);
            if (!Files.exists(statsFilepath)) {
                Files.createFile(statsFilepath);
                StringBuilder initContents = new StringBuilder("Word Stats\n");
                for (String word: OFFLINE_WORDLIST.OFFINE_WORDLIST) {
                    initContents.append("\"").append(word).append("\": <0-0-0>,\n");
                }
                Files.write(statsFilepath, Obfuscation.obfuscate(initContents.toString()).getBytes(StandardCharsets.UTF_8));
            }
            read = Obfuscation.deobfuscate(new String(Files.readAllBytes(statsFilepath), StandardCharsets.UTF_8));
            int commaIndex = 0;
            while (commaIndex != -1 && read.indexOf("\"", commaIndex) != -1) {
                WORD_STATS.put(extractWord(commaIndex), extractAmount(commaIndex));
                commaIndex = read.indexOf(",", commaIndex + 1);
            }
            validifyWords();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static String extractWord(int from) {
        int quoteIndex = read.indexOf("\"", from);
        return (read.substring(quoteIndex + 1, read.indexOf("\"", quoteIndex + 1)));
    }

    private static int[] extractAmount(int from) {
        int startIndex = read.indexOf("<", from);
        int leftMidIndex = read.indexOf("-", from);
        int rightMidIndex = read.indexOf("-", leftMidIndex + 1);
        int endIndex = read.indexOf(">", from);
        return new int[]{Integer.parseInt(read.substring(startIndex + 1, leftMidIndex)), Integer.parseInt(read.substring(leftMidIndex + 1, rightMidIndex)),
            Integer.parseInt(read.substring(rightMidIndex + 1, endIndex))};
    }

    private static void validifyWords() {
        HashSet<String> missingWords = new HashSet<>();
        for (String word: OFFLINE_WORDLIST.OFFINE_WORDLIST) {
            if (!WORD_STATS.containsKey(word)) {
                WORD_STATS.put(word, new int[]{0, 0, 0});
                missingWords.add(word);
            }
        }
        if (!missingWords.isEmpty()) {
            StringBuilder builder = new StringBuilder(read);
            for (String missingWord : missingWords) {
                builder.append("\"").append(missingWord).append("\": <0-0-0>,\n");
            }
            try {
                Files.write(statsFilepath, Obfuscation.obfuscate(builder.toString()).getBytes(StandardCharsets.UTF_8));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
