package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static pl.somapro.advent26.BaseUtil.cleanLines;
import static pl.somapro.advent26.BaseUtil.loadInputFile;

public class day8Test {

    @Test
    void solution1_1() {
        String input = loadInputFile("day8", "example1_1.txt");
        String[] lines = cleanLines(input);

        String seed = lines[0].split(": ")[1].trim();
        int pwdStart = Integer.parseInt(lines[1].split(": ")[1].trim());
        int pwdLength = Integer.parseInt(lines[2].split(": ")[1].trim());

        int textSize = pwdStart + pwdLength;
        int cursor = 0;
        int swapSize = 0;
        while (seed.length() < textSize) {
            for (int j = (cursor + swapSize); j >= cursor; j--) {
                seed += seed.charAt(j);
            }
            cursor++;
            swapSize++;
        }

        System.out.printf("Formatted text: %s\n", seed);
        Assertions.assertEquals("dceacbed", seed.substring(pwdStart-1, textSize-1));
    }

    @Test
    void solution1_2() {
        String input = loadInputFile("day8", "input.txt");
        String[] lines = cleanLines(input);

        String seed = lines[0].split(": ")[1].trim();
        int pwdStart = Integer.parseInt(lines[1].split(": ")[1].trim());
        int pwdLength = Integer.parseInt(lines[2].split(": ")[1].trim());

        int textSize = pwdStart + pwdLength;
        int cursor = 0;
        int swapSize = 0;
        while (seed.length() < textSize) {
            for (int j = (cursor + swapSize); j >= cursor; j--) {
                seed += seed.charAt(j);
            }
            cursor++;
            swapSize++;
        }

        System.out.printf("Formatted text: %s\n", seed);
        Assertions.assertEquals("gngnvpfmrjnvgjpf", seed.substring(pwdStart-1, textSize-1));
    }
}
