package code.net.rebelspark.hangman_client.util;

import java.nio.file.Path;
import java.nio.file.Paths;

public class CONSTANTS {
    public static final String VERSION_NUMBER = "ALPHA-0.3.2";
    public static String NEWEST_VERISON;
    public static final String WINDOW_NAME = "Hangman 2.0  --  " + VERSION_NUMBER + " BUILD 2026.12.02-08.08";

    public static final Path HANGMAN_PATH = Paths.get(System.getProperty("user.home"), ".hangman_rspark");
    public static final Path USER_PROFILE_SETTINGS_FILEPATH = Paths.get(HANGMAN_PATH.toString(), "settings", "user_settings.hangman");
    public static final Path USER_PROFILE_SUGGESTED_WORDS_PATH = Paths.get(HANGMAN_PATH.toString(), "suggested");
    public static final Path USER_WORD_STATS_PATH = Paths.get(HANGMAN_PATH.toString(), "stats");
    public static final int MINIMUM_WORD_LENGTH = 5;
    public static final int MAXIMUM_WORD_LENGTH = 12;
}
