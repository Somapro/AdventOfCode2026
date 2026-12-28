package pl.somapro.advent26;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.*;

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

    public static void saveToFile(Set<Integer> list, String fileName) {
        Path pathToInput = Path.of(fileName);
        File f = new File(pathToInput.toUri());
        try (OutputStream os = new FileOutputStream(f)) {
            list.forEach(i -> {
                try {
                    os.write(i.toString().concat("\n").getBytes(StandardCharsets.UTF_8));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void saveToFile(Map<String, String> resolvedVars, String fileName) {
        Path pathToInput = Path.of(fileName);
        File f = new File(pathToInput.toUri());
        try (OutputStream os = new FileOutputStream(f)) {
            resolvedVars.entrySet().forEach(entry -> {
                try {
                    os.write(entry.getKey().concat(": ").concat(entry.getValue()).concat("\n").getBytes(StandardCharsets.UTF_8));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Integer> loadFromFile(String fileName) {
        List<Integer> result = new ArrayList<>();
        Path pathToInput = Path.of(fileName);
        File f = new File(pathToInput.toUri());
        try (InputStream is = new FileInputStream(f)) {
            String[] allLines = new String(is.readAllBytes()).split("\n");
            for (String line : allLines) {
                result.add(Integer.parseInt(line.trim()));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return result;
    }
}
