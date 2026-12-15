package pl.somapro.advent26;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class day1 extends BaseUtil {
    public static void main(String[] args) {
        System.out.println("Elf puzzles");

//        String input = loadInputFile("day1", "example.txt");
        String input = loadInputFile("day1", "input.txt");

        System.out.printf(input);

        String[] ids = cleanLines(input);

        Map<String, Integer> output = new HashMap<>();
        for (String id : ids) {
            int counter = output.getOrDefault(id, 0);
            counter++;
            output.put(id, counter);
        }

        System.out.println("\n----");

        List<String> test = output.entrySet()
                .stream().sorted(Map.Entry.comparingByValue()).map(Map.Entry::getKey).toList().reversed();
        List<String> subListMax = test.subList(0, 3);
        System.out.printf("\nsubListMax: %s\n", subListMax);

        long result = 1;

        for (String numberText : subListMax) {
            result = result * Integer.parseInt(numberText);
        }

        System.out.printf("result: %d", result);

        List<String> subListMin = test.reversed().subList(0, 3);
        System.out.printf("\nsubListMin: %s\n", subListMin);

        result = 1;

        for (String numberText : subListMin) {
            result = result * Integer.parseInt(numberText);
        }

        System.out.printf("result min: %d", result);

    }
}