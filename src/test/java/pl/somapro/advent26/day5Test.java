package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static pl.somapro.advent26.BaseUtil.*;

public class day5Test {

    @Test
    void test1_octalNumber() {
        int decimalNumber = 123;
        String resultOctal = Integer.toOctalString(decimalNumber);

        Assertions.assertEquals("173", resultOctal);
    }

    @Test
    void test1_1() {
        String input = loadInputFile("day5", "example1_1.txt");
        String[] inputParts = input.trim().split(" ");

        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        Assertions.assertEquals(6, buttons.length);

        int screenVal = 0;
        screenVal = Button.press4Limit(screenVal, buttons[0]);
        Assertions.assertEquals(9, screenVal);

        screenVal = Button.press4Limit(screenVal, buttons[0]);
        Assertions.assertEquals(99, screenVal);
    }

    @Test
    void test1_1a() {
        String input = loadInputFile("day5", "example1_1.txt");
        String[] inputParts = input.trim().split(" ");

        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        int screenVal = 0;
        screenVal = Button.press4Limit(screenVal, buttons[0]);
        screenVal = Button.press4Limit(screenVal, buttons[1]);
        screenVal = Button.press4Limit(screenVal, buttons[0]);

        Assertions.assertEquals(819, screenVal);
    }

    @Test
    void test1_2() {
        String input = loadInputFile("day5", "example1_1.txt");
        String[] inputParts = input.trim().split(" ");

        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        Set<Integer> rezultat = new HashSet<>();

        int press1 = 0;
        int press2 = 0;
        int press3 = 0;
        int bSize = buttons.length;
        int totalChecks = bSize * bSize * bSize;
        for (int step = 0; step < totalChecks; step++) {
            int screenVal = 0;
            System.out.printf("Button pressed: %d, %d, %d\n", press1, press2, press3);
            screenVal = Button.press4Limit(screenVal, buttons[press1]);
            screenVal = Button.press4Limit(screenVal, buttons[press2]);
            screenVal = Button.press4Limit(screenVal, buttons[press3]);
            rezultat.add(screenVal);

            if (press1 < bSize-1) {
                press1++;
            } else {
                press1 = 0;
                press2++;

                if (press2 >= bSize) {
                    press2 = 0;
                    press3++;
                }
            }
        }

        System.out.printf("Number count: %d\n", rezultat.size());
        rezultat.forEach(l -> System.out.printf("%d\n", l));
        long sum = rezultat.stream().mapToLong(l -> l).sum();
        System.out.printf("Suma: %d\n", sum);

        Assertions.assertEquals(4268, sum);
    }

    @Test
    void test1_input() {
        String input = loadInputFile("day5", "input.txt");
        String[] inputParts = input.trim().split(" ");

        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        Set<Long> rezultat = new HashSet<>();

        int press1 = 0;
        int press2 = 0;
        int press3 = 0;
        int bSize = buttons.length;
        int totalChecks = bSize * bSize * bSize;
        for (int step = 0; step < totalChecks; step++) {
            long screenVal = 0;
//            System.out.printf("Button pressed: %d, %d, %d\n", press1, press2, press3);
            screenVal = Button.press(screenVal, buttons[press1]);
            screenVal = Button.press(screenVal, buttons[press2]);
            screenVal = Button.press(screenVal, buttons[press3]);
            rezultat.add(screenVal);

            if (press1 < bSize-1) {
                press1++;
            } else {
                press1 = 0;
                press2++;

                if (press2 >= bSize) {
                    press2 = 0;
                    press3++;
                }
            }
        }

        System.out.printf("Number count: %d\n", rezultat.size());
        rezultat.forEach(l -> System.out.printf("%d\n", l));
        long sum = rezultat.stream().mapToLong(l -> l).sum();
        System.out.printf("Suma: %d\n", sum);

        Assertions.assertEquals(17847, sum);
    }

    @Test
    void test1_input_b() {
        String input = loadInputFile("day5", "input.txt");
        String[] inputParts = input.trim().split(" ");

        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        Set<Long> rezultat = new HashSet<>();


        int noOfPresses = 3;
        int[] presses = new int[noOfPresses];
        int bSize = buttons.length;
        long totalChecks = (long) Math.pow(bSize, noOfPresses);
        for (int step = 0; step < totalChecks; step++) {
            long screenVal = 0;
            for (short i = 0; i < noOfPresses; i++) {
                screenVal = Button.press(screenVal, buttons[presses[i]], 4);
            }
            rezultat.add(screenVal);

            // Zwiększanie o 1 tablicy naciśnięć
            for (short i = 0; i < noOfPresses; i++) {
                if (presses[i] >= bSize-1) {
                    presses[i] = 0;
                } else {
                    presses[i]++;
                    break;
                }
            }
        }

        System.out.printf("Number count: %d\n", rezultat.size());
        rezultat.forEach(l -> System.out.printf("%d\n", l));
        long sum = rezultat.stream().mapToLong(l -> l).sum();
        System.out.printf("Suma: %d\n", sum);

        Assertions.assertEquals(17847, sum);
    }

    @Test
    void test2_input() {
        String input = loadInputFile("day5", "input.txt");
        String[] inputParts = input.trim().split(" ");
        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        Instant start = Instant.now();

        Set<Integer> rezultat = new HashSet<>();
        byte maxNumberOfPresses = 11;
        int[] presses = new int[maxNumberOfPresses];
        presses[0] = 2;
        byte bSize = (byte) buttons.length;
        byte bSizeMinusOne = (byte) (bSize - 1);
        long totalChecks = (long) Math.pow(bSize, maxNumberOfPresses);
        System.out.printf("Total checks to be made: %d\n", totalChecks);

//        int[] startingButtonsIdx = { 2, 4, 6 };

        for (long step = 0; step < totalChecks; step++) {
            int screenVal = 0;
            for (byte i = 0; i < maxNumberOfPresses; i++) {
                screenVal = Button.press4Limit(screenVal, buttons[presses[i]]);
                if (!rezultat.contains(screenVal)) {
                    rezultat.add(screenVal);
                    break;
                }
            }

            // Zwiększanie o 1 tablicy naciśnięć
            for (byte i = 0; i < maxNumberOfPresses; i++) {
                if (i == 0) {
                    if (presses[i] == 2) {
                        presses[i] = 4;
                        break;
                    } else if (presses[i] == 4) {
                        presses[i] = 6;
                        break;
                    } else {
                        presses[i] = 2;
                    }
                } else {
                    if (presses[i] >= bSizeMinusOne) {
                        presses[i] = 0;
                    } else {
                        presses[i]++;
                        break;
                    }
                }
            }
        }

        Instant end = Instant.now();

        System.out.printf("Number count: %d\n", rezultat.size());
//        rezultat.forEach(System.out::println);
        saveToFile(rezultat, "liczby_11.txt");
        long sum = rezultat.stream().mapToLong(l -> l).sum();
        System.out.printf("Suma: %d\n", sum);
        System.out.printf("Duration: %d s\n", Duration.between(start, end).toSeconds());

//        Assertions.assertEquals(17847, sum);
    }

    @Test
    void test2_input_continue() {
        String input = loadInputFile("day5", "input.txt");
        List<Integer> alreadyAdded = loadFromFile("liczby_10_iterative.txt");

        String[] inputParts = input.trim().split(" ");
        Button[] buttons = new Button[inputParts.length];

        for (int i = 0; i < inputParts.length; i++) {
            buttons[i] = new Button(inputParts[i]);
        }

        Instant start = Instant.now();

        Set<Integer> rezultat = new HashSet<>();
        byte maxNumberOfPresses = 9;
        int[] presses = new int[maxNumberOfPresses];
        presses[0] = 2;
        byte bSize = (byte) buttons.length;
        byte bSizeMinusOne = (byte) (bSize - 1);
        long totalChecks = (long) Math.pow(bSize, maxNumberOfPresses);
        System.out.printf("Total checks to be made: %d\n", totalChecks);

        int idx = 0;
        for (long step = 0; step < totalChecks; step++) {
            int screenVal = alreadyAdded.get(idx % alreadyAdded.size());
            idx++;
            for (byte i = 0; i < maxNumberOfPresses; i++) {
                screenVal = Button.press4Limit(screenVal, buttons[presses[i]]);
                if (!rezultat.contains(screenVal)) {
                    rezultat.add(screenVal);
                    break;
                }
            }

            // Zwiększanie o 1 tablicy naciśnięć
            for (byte i = 0; i < maxNumberOfPresses; i++) {
                if (presses[i] >= bSizeMinusOne) {
                    presses[i] = 0;
                } else {
                    presses[i]++;
                    break;
                }
            }
        }

        Instant end = Instant.now();
        rezultat.forEach(System.out::println);
        long sum = rezultat.stream().mapToLong(l -> l).sum();
        System.out.printf("Suma: %d\n", sum);
        System.out.printf("Duration: %d s\n", Duration.between(start, end).toSeconds());

        Assertions.assertEquals(44938430, sum);
    }
}
