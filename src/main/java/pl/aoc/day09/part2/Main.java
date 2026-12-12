package pl.aoc.day09.part2;

import java.util.Map;

import pl.aoc.common.Inputs;
import pl.aoc.day09.Surroundings;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day09/input.txt");
        char[][] board = lines.stream()
                .map(String::toCharArray)
                .toArray(char[][]::new);
        
        int rows = board.length;
        int cols = rows > 0 ? board[0].length : 0;

        int[] parent = new int[rows*cols];
        for (int i = 0; i < rows*cols; i++) {
            parent[i] = i;
        }

        String[][] candidatesByCell = new String[rows][cols];
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                candidatesByCell[i][j] = findCandidatesForCell("|-F7LJ", board, i, j);
            }
        }

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                if (board[i][j] != '.' && board[i][j] != '#') {
                    putConnectionHere(i, j, board[i][j], board, parent);
                }
            }
        }

        while (containsEmptyCell(board)) {
            fillCertainCandidatesUntilStable(board, candidatesByCell, parent);

            for(int i = 0; i < rows; i++) {
                for(int j = 0; j < cols; j++) {
                    if (candidatesByCell[i][j] != null) {
                        var row = i;
                        var col = j;
                        candidatesByCell[i][j] = candidatesByCell[i][j].chars()
                                .mapToObj(c -> (char) c)
                                .filter(c -> ifConnectionPossibleWithoutCycle(row, col, c, board, parent))
                                .map(String::valueOf)
                                .collect(java.util.stream.Collectors.joining());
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

    private static void fillCertainCandidatesUntilStable(char[][] board, String[][] candidatesByCell, int[] parent) {
        int rows = board.length;
        int cols = rows > 0 ? board[0].length : 0;
        boolean changed;
        do {
            changed = false;
            for(int i = 0; i < rows; i++) {
                for(int j = 0; j < cols; j++) {
                    if (board[i][j] == '.' && candidatesByCell[i][j] != null && candidatesByCell[i][j].length() == 1) {
                        putConnectionHere(i, j, candidatesByCell[i][j].charAt(0), board, parent);
                        changed = true;
                    }
                }
            }
            for(int i = 0; i < rows; i++) {
                for(int j = 0; j < cols; j++) {
                    var updatedCandidates = findCandidatesForCell(candidatesByCell[i][j], board, i, j);
                    if (!java.util.Objects.equals(candidatesByCell[i][j], updatedCandidates)) {
                        changed = true;
                    }
                    candidatesByCell[i][j] = updatedCandidates;
                }
            }
        } while (changed);
    }

    private static boolean ifConnectionPossibleWithoutCycle(int row, int col, char connection, char[][] board, int[] parent) {
        // board[row][col] = connection;
        var rowSize = board[0].length;
        int el1;
        int el2;

        switch (connection) {
            case '-' -> {
                el1 = row * rowSize + col - 1;
                el2 = row * rowSize + col + 1;
            }
            case '|' -> {
                el1 = (row - 1) * rowSize + col;
                el2 = (row + 1) * rowSize + col;
            }
            case 'F' -> {
                el1 = (row + 1) * rowSize + col;
                el2 = row * rowSize + col + 1;
            }
            case '7' -> {
                el1 = (row + 1) * rowSize + col;
                el2 = row * rowSize + col - 1;
            }
            case 'L' -> {
                el1 = (row - 1) * rowSize + col;
                el2 = row * rowSize + col + 1;
            }
            case 'J' -> {
                el1 = (row - 1) * rowSize + col;
                el2 = row * rowSize + col - 1;
            }
            default -> {
                return false;
            }
        }

        return findRoot(parent, el1) != findRoot(parent, el2);
    }

    private static boolean containsEmptyCell(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == '.') {
                    return true;
                }
            }
        }
        return false;
    }

    private static void putConnectionHere(int row, int col, char connection, char[][] board, int[] parent) {
        board[row][col] = connection;
        var rowSize = board[0].length;
        var el = row * rowSize + col;

        //when we run this function means connections is possible
        if (connection == '-') {
            var elLeft = row * rowSize + col - 1;
            var elRight = row * rowSize + col + 1;

            union(parent, elLeft, el);
            union(parent, elRight, el);
        } else if (connection == '|') {
            var elUp = (row - 1) * rowSize + col;
            var elDown = (row + 1) * rowSize + col;

            union(parent, elUp, el);
            union(parent, elDown, el);
        } else if (connection == 'F') {
            var elDown = (row + 1) * rowSize + col;
            var elRight = row * rowSize + col + 1;

            union(parent, elDown, el);
            union(parent, elRight, el);
        } else if (connection == '7') {
            var elDown = (row + 1) * rowSize + col;
            var elLeft = row * rowSize + col - 1;

            union(parent, elDown, el);
            union(parent, elLeft, el);
        } else if (connection == 'L') {
            var elUp = (row - 1) * rowSize + col;
            var elRight = row * rowSize + col + 1;

            union(parent, elUp, el);
            union(parent, elRight, el);
        } else if (connection == 'J') {
            var elUp = (row - 1) * rowSize + col;
            var elLeft = row * rowSize + col - 1;

            union(parent, elUp, el);
            union(parent, elLeft, el);
        }
    }

    private static void union(int[] parent, int el1, int el2) {
        int root1 = findRoot(parent, el1);
        int root2 = findRoot(parent, el2);
        if (root1 != root2) {
            parent[root2] = root1;
        }
    }

    private static int findRoot(int[] parent, int element) {
        if (parent[element] != element) {
            parent[element] = findRoot(parent, parent[element]);
        }
        return parent[element];
    }

    private static String findCandidatesForCell(String connections, char[][] board, int row, int col) {
        if (board[row][col] != '.') {
            return null;
        }
        var surroundings = getSurroundings(board, row, col);
        var candidates = connections.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> surroundings.canWeUseThisConnectionHere(c))
                .map(String::valueOf)
                .collect(java.util.stream.Collectors.joining());
        
        return candidates;
    }

    private static Surroundings getSurroundings(char[][] board, int row, int col) {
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
