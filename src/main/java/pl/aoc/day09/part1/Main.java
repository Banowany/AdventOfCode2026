package pl.aoc.day09.part1;

import java.util.Map;

import pl.aoc.common.Inputs;
import pl.aoc.day09.ConnectStatus;
import pl.aoc.day09.Surroundings;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day09/input.txt");
        char[][] board = lines.stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
        
        int rows = board.length;
        int cols = rows > 0 ? board[0].length : 0;

        boolean isSomethingChanged = true;
        while (isSomethingChanged) {
            isSomethingChanged = false;
            for (int i = 0; i < rows; i++) {
                for(int j = 0; j < cols; j++) {
                    var surroundings = getSurroundings(board, i, j);
                    if (board[i][j] == '.') {
                        var possibleConnections = "|-F7LJ".chars()
                                .mapToObj(c -> (char) c)
                                .filter(c -> surroundings.canWeUseThisConnectionHere(c))
                                .toList();
                        if (possibleConnections.size() == 1) {
                            board[i][j] = possibleConnections.getFirst();
                            isSomethingChanged = true;
                        }
                    }
                }
            }
        }

        Map<Character, Integer> printingTimes = Map.of(
            '|', 2,
            '-', 3,
            'F', 5,
            '7', 7,
            'L', 11,
            'J', 13
        );

        long sum = 0;
        for (int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                if(board[i][j] != '.' && board[i][j] != '#') {
                    var tmp = 1 + i + j*1000;
                    sum += tmp * printingTimes.get(board[i][j]);
                }
            }
        }
        System.out.println(sum);
    }

    static Surroundings getSurroundings(char[][] board, int row, int col) {
        return new Surroundings(
                valueAt(board, row, col - 1),
                valueAt(board, row - 1, col),
                valueAt(board, row + 1, col),
                valueAt(board, row, col + 1));
    }

    private static char valueAt(char[][] board, int row, int col) {
        if (row < 0 || row >= board.length || col < 0 || col >= board[row].length) {
            return '#';
        }
        return board[row][col];
    }
}
