package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static pl.somapro.advent26.BaseUtil.cleanLines;
import static pl.somapro.advent26.BaseUtil.loadInputFile;

public class day9Test {

//    following tiles:
//       # is an obstruction; no traces can pass through this tile.
//       . is a damaged trace. A trace clearly was supposed to be here, but you can't tell what shape it needs to be.
//       | is a vertical trace. It connects to the tiles above and below it.
//       - is a horizontal trace. It connects to its left and right.
//
//    The last four types of tiles are all corner-shaped traces:
//       F connects to the tile below it and the tile to the right.
//       7 connects to the tile below it and the tile to the left.
//       L connects to the tile above it and the tile to the right.
//       J connects to the tile above it and the tile to the left.

//    number of microseconds to print:
//       | takes 2 microseconds to print.
//       - takes 3 microseconds to print.
//       F takes 5 microseconds to print.
//       7 takes 7 microseconds to print.
//       L takes 11 microseconds to print.
//       J takes 13 microseconds to print.

    Map<Character, Integer> baseTime = new HashMap<>();

    @BeforeEach
    void setup() {
        baseTime.put('|', 2);
        baseTime.put('-', 3);
        baseTime.put('F', 5);
        baseTime.put('7', 7);
        baseTime.put('L', 11);
        baseTime.put('J', 13);
    }

    @Test
    void solution1_1() {
        String input = loadInputFile("day9", "example1_1.txt");
        String[] lines = cleanLines(input);
        int boardWidth = lines[0].length();
        int boardHeight = lines.length;

        // X,Y
        char[][] board = new char[boardWidth+2][boardHeight+2];

        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                board[x][y] = lines[y-1].charAt(x-1);
            }
        }

        deduce(board, boardWidth, boardHeight);

        printBoard(board, boardWidth, boardHeight);

        long result = estimateTime(board, boardWidth, boardHeight);

        Assertions.assertEquals(290521, result);
    }

    @Test
    void solution1_2() {
        String input = loadInputFile("day9", "example1_2.txt");
        String[] lines = cleanLines(input);
        int boardWidth = lines[0].length();
        int boardHeight = lines.length;

        // X,Y
        char[][] board = new char[boardWidth+2][boardHeight+2];

        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                board[x][y] = lines[y-1].charAt(x-1);
            }
        }

        long result = estimateTime(board, boardWidth, boardHeight);

        Assertions.assertEquals(50104, result);
    }

    @Test
    void solution1_3a() {
        String input = loadInputFile("day9", "example1_3a.txt");
        String[] lines = cleanLines(input);
        int boardWidth = lines[0].length();
        int boardHeight = lines.length;

        // X,Y
        char[][] board = new char[boardWidth+2][boardHeight+2];

        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                board[x][y] = lines[y-1].charAt(x-1);
            }
        }

        long result = estimateTime(board, boardWidth, boardHeight);

        Assertions.assertEquals(1853455, result);
    }

    @Test
    void solution1_3() {
        String input = loadInputFile("day9", "example1_3.txt");
        String[] lines = cleanLines(input);
        int boardWidth = lines[0].length();
        int boardHeight = lines.length;

        // X,Y
        char[][] board = new char[boardWidth+2][boardHeight+2];

        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                board[x][y] = lines[y-1].charAt(x-1);
            }
        }

        deduce(board, boardWidth, boardHeight);

        printBoard(board, boardWidth, boardHeight);

        long result = estimateTime(board, boardWidth, boardHeight);

        Assertions.assertEquals(1853455, result);
    }

    private long estimateTime(char[][] board, int boardWidth, int boardHeight) {
        long estimate = 0;
        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                int base = baseTime.getOrDefault(board[x][y], 0);
                estimate += base * (y + (x-1L) * 1000L);
            }
        }

        return estimate;
    }

    private void deduce(char[][] board, int boardWidth, int boardHeight) {
        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                char c = board[x][y];

                if (c == '#') {
                    continue;
                } else if (c == '.') {
                    // Tile is empty - check if can be placed
                    // Corners
                    if (x == 1 && y == 1) {
                        board[x][y] = 'F';
                    } else if (x == boardWidth && y == 1) {
                        board[x][y] = '7';
                    } else if (x == 1 && y == boardHeight) {
                        board[x][y] = 'L';
                    } else if (x == boardWidth && y == boardHeight) {
                        board[x][y] = 'J';
                    }

                    // edges
                    // Top edge
                    if (y == 1 && x > 1 && x < boardWidth) {
                        if ((board[x+1][y] == '#' || board[x+1][y] == 'F' || board[x+1][y] == '.') &&
                                (board[x-1][y] == 'F') &&
                                (board[x][y+1] == '.' || board[x][y+1] == '|' ||
                                        board[x][y+1] == 'L' ||
                                        board[x][y+1] == 'J')) {
                            board[x][y] = '7';
                        } else if ((board[x-1][y] == '#' || board[x-1][y] == '7') &&
                                (board[x][y+1] == '.' || board[x][y+1] == 'L' ||
                                        board[x][y+1] == '|' || board[x][y+1] == 'J')) {
                            board[x][y] = 'F';
                        }
                    }

                    // Left edge
                    if (y > 1 && y < boardHeight && x == 1) {
                        if ((board[x][y-1] == 'F' || board[x][y-1] == '|') &&
                                (board[x+1][y] == '-' || board[x+1][y] == 'J') &&
                                (board[x][y+1] == 'F' || board[x][y+1] == '#')) {
                            board[x][y] = 'L';
                        } else if ((board[x][y-1] == '#' || board[x][y-1] == 'L') &&
                                (board[x][y+1] == '|' || board[x][y+1] == 'L') || board[x][y-1] == 'L') {
                            board[x][y] = 'F';
                        }
                    }

                    // Bottom edge
                    if (y == boardHeight && x > 1 && x < boardWidth) {
                        if ((board[x+1][y] == '#' || board[x+1][y] == 'L') &&
                                (board[x][y-1] == 'F' || board[x][y-1] == '|' ||
                                        board[x][y-1] == '7' ||
                                        board[x][y-1] == '.')) {
                            board[x][y] = 'J';
                        } else if ((board[x-1][y] == '#' || board[x-1][y] == 'J' ||
                                board[x-1][y] == '.') &&
                                (board[x][y-1] == '|' || board[x][y-1] == 'F' ||
                                        board[x][y-1] == '.' || board[x][y-1] == '7')) {
                            board[x][y] = 'L';
                        }
                    }

                    // Right edge
                    if (y > 1 && y < boardHeight && x == boardWidth) {
                        if ((board[x][y-1] == '|' || board[x][y-1] == '7' || board[x][y-1] == '.') &&
                                (board[x][y+1] == '#' || board[x][y+1] == '.' ||
                                        board[x][y+1] == '7')) {
                            board[x][y] = 'J';
                        } else if (((board[x][y-1] == '#' || board[x][y-1] == '.' || board[x][y-1] == 'J') &&
                                (board[x][y+1] == '|' || board[x][y+1] == '.' || board[x][y+1] == 'J')) ||
                                ((board[x][y-1] == 'J' || board[x][y-1] == '#') && (board[x][y+1] == '|' || board[x][y+1] == 'J'))) {
                            board[x][y] = '7';
                        }
                    }

                    // Middle
                    if (y > 1 && y < boardHeight && x > 1 && x < boardHeight) {
                        if ((board[x+1][y] == 'F' &&
                                !(board[x-1][y] == '|' || board[x-1][y] == '#' || board[x-1][y] == 'J' || board[x-1][y] == '7')) ||
                                ((board[x][y-1] == '7' || board[x][y-1] == '|' || board[x][y-1] == 'F') && (board[x][y+1] == '#' || board[x][y+1] == '-' || board[x][y+1] == '7' || board[x][y+1] == 'F'))) {
                            board[x][y] = 'J';
                        }
                        if ((board[x-1][y] == '|' || board[x-1][y] == '#') &&
                                !(board[x][y+1] == 'L' || board[x][y+1] == 'J' || board[x][y+1] == '|') &&
                                !(board[x+1][y] == 'F' || board[x+1][y] == 'L' || board[x+1][y] == '#' || board[x+1][y] == '7')) {
                            board[x][y] = 'L';
                        }
                        if ((board[x][y-1] == 'L' || board[x][y-1] == '#' || board[x][y-1] == 'J' || board[x][y-1] == '-') &&
                                (board[x+1][y] == '#' || board[x+1][y] == 'L' || board[x+1][y] == '|' || board[x+1][y] == 'F')) {
                            board[x][y] = '7';
                        }
                        if ((board[x][y-1] == '#' || board[x][y-1] == 'L' || board[x][y-1] == '-' || board[x][y-1] == 'J') && board[x-1][y] == 'J' && board[x+1][y] == '-' && (board[x][y+1] == 'L' || board[x][y+1] == 'J' || board[x][y+1] == '|')) {
                            board[x][y] = 'F';
                        }
                    }
                        // count number of surrounding tiles taken
//                        int counter = 0;
//                        counter += board[x-1][y] != '.' ? 1 : 0;
//                        counter += board[x+1][y] != '.' ? 1 : 0;
//                        counter += board[x][y-1] != '.' ? 1 : 0;
//                        counter += board[x][y+1] != '.' ? 1 : 0;

//                        if (counter != 2) {
//                            continue;
//                        }

//                        if ((board[x-1][y] == '-' || board[x-1][y] == 'L' || board[x-1][y] == '.') &&
//                                (board[x+1][y] == 'F' || board[x+1][y] == '#' || board[x+1][y] == '|' || board[x+1][y] == 'L') &&
//                                (board[x][y-1] == '|' || board[x][y-1] == '.' || board[x][y-1] == 'F' || board[x][y-1] == '7') &&
//                                (board[x][y+1] == '#' || board[x][y+1] == 'F' || board[x][y+1] == '7' || board[x][y+1] == '-' || board[x][y+1] == '.')) {
//                            board[x][y] = 'J';
//                        } else if ((board[x-1][y] == '|' || board[x-1][y] == '#' || board[x-1][y] == 'J' || board[x-1][y] == '7') &&
//                                (board[x+1][y] == '-' || board[x+1][y] == 'J' || board[x+1][y] == '7' || board[x+1][y] == '.') &&
//                                (board[x][y-1] == '#' || board[x][y-1] == '.' || board[x][y-1] == 'L' || board[x][y-1] == 'J' || board[x][y-1] == '-') &&
//                                (board[x][y+1] == '|' || board[x][y+1] == 'L' || board[x][y+1] == 'J' || board[x][y+1] == '.')) {
//                            board[x][y] = 'F';
//                        } else if ((board[x-1][y] == '-' || board[x-1][y] == 'L' || board[x-1][y] == 'F' || board[x-1][y] == '.') &&
//                                (board[x+1][y] == 'L' || board[x+1][y] == 'F' || board[x+1][y] == '#' || board[x+1][y] == '.' || board[x+1][y] == '|') &&
//                                (board[x][y-1] == '#' || board[x][y-1] == '.' || board[x][y-1] == 'L' || board[x][y-1] == 'J' || board[x][y-1] == '-') &&
//                                (board[x][y+1] == '|' || board[x][y+1] == 'L' || board[x][y+1] == 'J' || board[x][y+1] == '.')) {
//                            board[x][y] = '7';
//                        } else if ((board[x-1][y] == 'J' || board[x-1][y] == '7' || board[x-1][y] == '#' || board[x-1][y] == '.') &&
//                                (board[x+1][y] == '-' || board[x+1][y] == 'J' || board[x+1][y] == '7' || board[x+1][y] == '.') &&
//                                (board[x][y-1] == '|' || board[x][y-1] == '.' || board[x][y-1] == 'F' || board[x][y-1] == '7') &&
//                                (board[x][y+1] == '#' || board[x][y+1] == '.' || board[x][y+1] == '7' || board[x][y+1] == 'F' || board[x][y+1] == '-')) {
//                            board[x][y] = 'L';
//                        }
//                    }
                }
            }
        }

        // Add another loops for lines - Horizontal
        for (int y = 1; y <= boardHeight; y++) {
            char prev = '0';
            for (int x = 1; x <= boardWidth; x++) {
                char c = board[x][y];

                if (c == '.') {
                    if (prev != '0') {
                        if (prev == 'F' && board[x + 1][y] == '7') {
                            board[x][y] = '-';
                        } else if (prev == 'L' && board[x + 1][y] == 'J') {
                            board[x][y] = '-';
                        }
                    }
                }

                if (c == '#') {
                    continue;
                } else if (c == 'F' || c == 'L') {
                    prev = c;
                } else {
                    prev = '0';
                }
            }
        }
    }

    private void printBoard(char[][] board, int boardWidth, int boardHeight) {
        for (int y = 1; y <= boardHeight; y++) {
            for (int x = 1; x <= boardWidth; x++) {
                System.out.print(board[x][y]);
            }
            System.out.println();
        }
    }
}
