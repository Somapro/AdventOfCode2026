package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static pl.somapro.advent26.BaseUtil.cleanLines;
import static pl.somapro.advent26.BaseUtil.loadInputFile;

public class day4Test {

    private final Character[] possibleInstrs = new Character[] {
            'r', 'o', 'y', 'g', 'b', 'v'
    };

    @Test
    void test1_1() {
        String input = loadInputFile("day4", "example1_1.txt");
        String[] lines = cleanLines(input);

        int counter = calculateInstructions(lines);

        Assertions.assertEquals(16, counter);
    }

    @Test
    void test1_input() {
        String input = loadInputFile("day4", "input.txt");
        String[] lines = cleanLines(input);

        int counter = calculateInstructions(lines);

        Assertions.assertEquals(8052, counter);
    }

    @Test
    void test2_1() {
        String input = loadInputFile("day4", "example2_1.txt");
        String[] lines = cleanLines(input);

        int counter = calculateInstructions(lines);

//        System.out.printf("\nFinal result: %d\n", counter);
        Assertions.assertEquals(31, counter);
    }

    @Test
    void test2_2() {
        String input = loadInputFile("day4", "example2_2.txt");

        int counter = calculateInstruction(input.trim());

        System.out.printf("\nFinal result: %d\n", counter);
        Assertions.assertEquals(16, counter);
    }

    @Test
    void test2_input() {
        String input = loadInputFile("day4", "input.txt");

        input = input.trim().replace("\n", "");

        System.out.printf("\nLength of input: %d\n", input.length());

        int counter = calculateInstruction(input);

        System.out.printf("\nFinal result: %d\n", counter);
        Assertions.assertEquals(1984, counter);
    }

    private int calculateInstruction(String instrSet) {
        int counter = instrSet.length();
        int instrSize = instrSet.length();

        String pattern = "";
        for (int i = 0; i < instrSize; i++) {
            // Dodanie znaku do patterna
            pattern += instrSet.charAt(i);

            //System.out.printf("Checking pattern: %s\n", pattern);

            // Check if pattern can fill the instr
            int patternSize = pattern.length();
            boolean patternNotMatched = false;
            for (int j = 0; j < instrSet.length(); j++) {
                char ic = instrSet.charAt(j);
                char pc = pattern.toCharArray()[j % patternSize];

                if (pc != '?' && pc != ic && ic != '?') {
                    patternNotMatched = true;
                    break;
                }
            }


            if (!patternNotMatched && patternSize < counter) {
                System.out.printf("Matching pattern: %s, size: %d\n", pattern, patternSize);
                counter = patternSize;
            }
        }

        return counter;
    }

    private int calculateInstructions(String[] lines) {
        int counter = 0;
        for (String instrSet : lines) {
            List<String> possibleInstrSets = new ArrayList<>();
            int howManyUnknowns = countUnknownInstrs(instrSet);
            if (howManyUnknowns == 0) {
                possibleInstrSets.add(instrSet);

                int minNoOfInstrs = instrSetEvaulator(possibleInstrSets);
                counter += minNoOfInstrs;
            } else if (howManyUnknowns == instrSet.length() || howManyUnknowns == instrSet.length() - 1) {
                counter += 1;
            } else {
                List<String> differentInstrSets = new ArrayList<>();
                differentInstrSets.add("");
                System.out.println("Calculating permutations: ");
                for (int i = 0; i < instrSet.length(); i++) {
                    Character c = instrSet.charAt(i);
                    System.out.print(""+c);
                    ArrayList<String> toBeAdded = new ArrayList<>();
                    if (c.equals('?')) {
                        while (!differentInstrSets.isEmpty()) {
                            String updatedInstr = differentInstrSets.removeFirst();
                            for (Character rep : possibleInstrs) {
                                toBeAdded.add(updatedInstr + rep);
                            }
                        }
                        differentInstrSets.addAll(toBeAdded);
                    } else {
                        int size = differentInstrSets.size();
                        for (int j = 0; j < size; j++) {
                            String updatedInstr = differentInstrSets.remove(j);
                            differentInstrSets.add(j, updatedInstr + c);
                        }
                    }
                }
                possibleInstrSets.addAll(differentInstrSets);
                System.out.printf("Calculating permutations: Done: %d\n", differentInstrSets.size());
                int minNoOfInstrs = instrSetEvaulator(possibleInstrSets);
                counter += minNoOfInstrs;
            }
        }
        return counter;
    }

    private int instrSetEvaulator(List<String> possibleInstrSets) {
        // See through the pattern and check minimal number of instructions to repeat it
        String pattern = "";
        int counter = possibleInstrSets.get(0).length();
        for (String candidInstrSet : possibleInstrSets) {
//            System.out.printf("example line: %s\n", candidInstrSet);
            pattern = "";
            for (int i = 0; i < candidInstrSet.length(); i++) {
                char c = candidInstrSet.charAt(i);
                pattern += c;

                // Po dodaniu litery sprawdź cały ciąg znaków tym wzorcem
                int patternSize = pattern.length();
                char[] extendedPattern = new char[candidInstrSet.length()];
                for (int j = 0; j < candidInstrSet.length(); j++) {
                    extendedPattern[j] = pattern.toCharArray()[j % patternSize];
                }
                String extPatternText = new String(extendedPattern);
                if (extPatternText.equals(candidInstrSet)) {
                    if (pattern.length() < counter) {
                        System.out.printf("Found smaller pattern: %s\n", pattern);
                        counter = pattern.length();
                    }
                }
            }
        }
        System.out.printf("Partial counter: %d\n", counter);
        return counter;
    }

    private int countUnknownInstrs(String instrSet) {
        int result = 0;
        for (int i = 0; i < instrSet.length(); i++) {
            if (instrSet.charAt(i) == '?')
                result++;
        }

        return result;
    }
}
