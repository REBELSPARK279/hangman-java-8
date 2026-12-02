package code.net.rebelspark.hangman_client.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Obfuscation {
    public static String obfuscate(String in) {
        byte[] outBytes = in.getBytes(StandardCharsets.UTF_8);
        for (int i = 0; i < outBytes.length; i++) {
            outBytes[i] ^= (byte)(127 ^ (i + 4));
            outBytes[i] *= -1;
        }
        return Base64.getEncoder().encodeToString(outBytes);
    }

    public static String deobfuscate(String in) {
        byte[] outBytes = Base64.getDecoder().decode(in);
        for (int i = 0; i < outBytes.length; i++) {
            outBytes[i] *= -1;
            outBytes[i] ^= (byte)(127 ^ (i + 4));
        }
        return new String(outBytes, StandardCharsets.UTF_8);
    }
}
