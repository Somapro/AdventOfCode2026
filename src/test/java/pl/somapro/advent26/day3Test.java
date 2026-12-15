package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static pl.somapro.advent26.BaseUtil.cleanLines;
import static pl.somapro.advent26.BaseUtil.loadInputFile;

public class day3Test {

    @Test
    void Part1_1() {
        String input = loadInputFile("day3", "example1_1.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(1, result);
    }

    @Test
    void Part1_2() {
        String input = loadInputFile("day3", "example1_2.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(2, result);
    }

    @Test
    void Part1_3() {
        String input = loadInputFile("day3", "example1_3.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(2, result);
    }

    @Test
    void Part1_4() {
        String input = loadInputFile("day3", "example1_4.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(2, result);
    }

    @Test
    void Part1_5() {
        String input = loadInputFile("day3", "example1_5.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(5, result);
    }

    @Test
    void Part1_6() {
        String input = loadInputFile("day3", "example1_6.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(30, result);
    }

    @Test
    void Part1_input() {
        String input = loadInputFile("day3", "input.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result = calculateSquares(grid, lines.length, lines[0].length());

        Assertions.assertEquals(316, result);
    }

    @Test
    void Part2_1() {
        String input = loadInputFile("day3", "example2_1.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(1, result);
    }

    @Test
    void Part2_2() {
        String input = loadInputFile("day3", "example2_2.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(1, result);
    }

    @Test
    void Part2_3() {
        String input = loadInputFile("day3", "example2_3.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(1, result);
    }

    @Test
    void Part2_4_0() {
        String input = loadInputFile("day3", "example2_4_0.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(6, result);
    }

    @Test
    void Part2_4() {
        String input = loadInputFile("day3", "example2_4.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(6, result);
    }

    @Test
    void Part2_5() {
        String input = loadInputFile("day3", "example2_5.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(5, result);
    }

    @Test
    void Part2_6() {
        String input = loadInputFile("day3", "example2_6.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        Assertions.assertEquals(196, result);
    }

    @Test
    void Part2_input() {
        String input = loadInputFile("day3", "input.txt");
        String[] lines = cleanLines(input);
        Boolean[][] grid = prepareGrid(lines);

        int result1 = calculateSquares(grid, lines.length, lines[0].length());
        int result2 = calculateRotSquares(grid, lines.length, lines[0].length());
        int result = result1 + result2;

        System.out.printf("Result : %d", result);
//        Assertions.assertEquals(196, result);
    }

    private static Boolean[][] prepareGrid(String[] lines) {
        Boolean[][] grid = new Boolean[lines.length][lines[0].length()]; // y,x
        for (int y = 0; y< lines.length; y++) {
            for (int x = 0; x< lines[0].length(); x++) {
                grid[y][x] = lines[y].charAt(x) == '#';
            }
        }
        return grid;
    }

    private static int calculateSquares(Boolean[][] grid, int yLen, int xLen) {
        List<String> squares = new ArrayList<>();

        for (int y = 0; y < yLen; y++) {
            for (int x = 0; x < xLen; x++) {
                if (grid[y][x]) {
                    // Start of square
                    for (int wx = x + 1; wx <xLen; wx++) {
                        if (grid[y][wx]) {
                            // Another corner X axis
                            int size = wx - x;

                            // Check other two corners
                            if ((y + size < grid.length) && grid[y + size][x] &&
                                    grid[y + size][wx]) {
                                // We have all the corners
                                String square = x + "_" + y + "_" + size;
                                if (squares.contains(square)) {
                                    // There is already square like that!
                                    continue;
                                }
                                squares.add(square);
                                System.out.printf("\nSquare: x: %d, y: %d, s: %d", x, y, size);
                            }
                        }
                    }
                }
            }
        }

        System.out.printf("\nFinal squares: %s", squares);
        System.out.printf("\nFinal squares size: %s", squares.size());

        return squares.size();
    }

    private static int calculateRotSquares(Boolean[][] grid, int yLen, int xLen) {
        List<String> squares = new ArrayList<>();

        // TODO: sum up dx and dy for each corner and those should equal

        for (int y = 0; y < yLen; y++) {
            for (int x = 0; x < xLen; x++) {
                if (grid[y][x]) {
                    // Start of square
                        for (int wy = y + 1; wy <yLen; wy++) {
                            for (int wx = x + 1; wx <xLen; wx++) {
                            if (grid[wy][wx]) {
                               // There could be another corner here
                               // Calculate diff from startpoint to this corner
                                int dy = wy - y;
                                int dx = wx - x;

                                // Now translate 180 and 270 for other two corners check
                                int y3 = wy + dx;
                                int x3 = wx - dy;

//                                x3 = normal(xLen, x3);
//                                y3 = normal(yLen, y3);
                                if (isNotNormal(xLen, x3) || isNotNormal(yLen, y3)) {
                                    continue;
                                }

                                if (grid[y3][x3]) {
                                    // Third corner

                                    int y4 = y3 - dy;
                                    int x4 = x3 - dx;

//                                    x4 = normal(xLen, x4);
//                                    y4 = normal(yLen, y4);
                                    if (isNotNormal(xLen, x4) || isNotNormal(yLen, y4)) {
                                        continue;
                                    }

                                    if (grid[y4][x4]) {
                                        // We have all the corners
                                        String square = x + "_" + y + "_" + dx + "_" + dy;

                                        if (squares.contains(square)) {
                                            // There is already square like that!
                                            continue;
                                        }
                                        squares.add(square);
                                        System.out.printf("\nSquare: x: %d, y: %d, dx: %d, dy: %d", x, y, dx, dy);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        System.out.printf("\nFinal rot squares: %s", squares);
        System.out.printf("\nFinal rot squares size: %s", squares.size());

        return squares.size();
    }

    private static int normal(int len, int coord) {
        if (coord >= len) {
            coord = coord - len;
        } else if (coord < 0) {
            coord = len + coord;
        }
        return coord;
    }

    private static boolean isNotNormal(int len, int coord) {
        return coord < 0 || coord >= len;
    }
}
