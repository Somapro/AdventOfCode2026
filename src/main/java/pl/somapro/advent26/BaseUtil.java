package pl.somapro.advent26;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Path;

public class BaseUtil {

    public static String loadInputFile(String day, String file) {
        Path pathToInput = Path.of("src", "main", "resources", day, file);
        File f = new File(pathToInput.toUri());
        try (InputStream is = new FileInputStream(f)) {
            return new String(is.readAllBytes(), Charset.defaultCharset());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String[] cleanLines(String text) {
        String[] ids;
        if (text.contains("\r")) {
            ids = text.split("\r\n");
        } else {
            ids = text.split("\n");
        }
        String[] cleaned = new String[ids.length];
        for (int i = 0; i < ids.length; i++) {
            cleaned[i] = ids[i].trim();
        }

        return cleaned;
    }
}
