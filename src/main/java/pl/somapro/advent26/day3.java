package pl.somapro.advent26;

import java.util.ArrayList;
import java.util.List;

public class day3 extends BaseUtil {
    public static void main(String[] args) {
        System.out.println("Elf puzzles");

//        String input = loadInputFile("day3", "example1_6.txt");
        String input = loadInputFile("day3", "input.txt");

        System.out.printf(input);

        String[] lines = cleanLines(input);
        Boolean[][] grid = new Boolean[lines.length][lines[0].length()]; // y,x
        for (int y=0; y<lines.length; y++) {
            for (int x=0; x<lines[0].length(); x++) {
                grid[y][x] = lines[y].charAt(x) == '#';
            }
        }

        calculateSquares(grid, lines.length, lines[0].length());
    }

    private static void calculateSquares(Boolean[][] grid, int yLen, int xLen) {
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
    }
}
