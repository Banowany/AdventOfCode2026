package pl.aoc.day09.part2;

import java.util.Scanner;

import pl.aoc.common.Inputs;
import pl.aoc.day09.Surroundings;

public class Main {
    public static void main(String[] args) {
        var lines = Inputs.lines("day09/example.txt");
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

        var scanner = new Scanner(System.in);
        int iteration = 0;
        while (containsEmptyCell(board)) {
            for(int i = 0; i < rows; i++) {
                for(int j = 0; j < cols; j++) {
                    if (candidatesByCell[i][j] != null && candidatesByCell[i][j].length() == 1) {
                        putConnectionHere(i, j, candidatesByCell[i][j].charAt(0), board, parent);
                    }
                }
            }
            for(int i = 0; i < rows; i++) {
                for(int j = 0; j < cols; j++) {
                    candidatesByCell[i][j] = findCandidatesForCell(candidatesByCell[i][j], board, i, j);
                }
            }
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
            iteration++;
            if (iteration % 100 == 0) {
                printBoard(board);
                System.out.println("Naciśnij Enter, aby kontynuować...");
                scanner.nextLine();
            }
        }
    }

    private static void printBoard(char[][] board) {
        for (char[] row : board) {
            System.out.println(new String(row));
        }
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

            if (isOccupiedCell(board, row, col - 1)) {
                union(parent, elLeft, el);
            }
            if (isOccupiedCell(board, row, col + 1)) {
                union(parent, elRight, el);
            }
        } else if (connection == '|') {
            var elUp = (row - 1) * rowSize + col;
            var elDown = (row + 1) * rowSize + col;

            if (isOccupiedCell(board, row - 1, col)) {
                union(parent, elUp, el);
            }
            if (isOccupiedCell(board, row + 1, col)) {
                union(parent, elDown, el);
            }
        } else if (connection == 'F') {
            var elDown = (row + 1) * rowSize + col;
            var elRight = row * rowSize + col + 1;

            if (isOccupiedCell(board, row + 1, col)) {
                union(parent, elDown, el);
            }
            if (isOccupiedCell(board, row, col + 1)) {
                union(parent, elRight, el);
            }
        } else if (connection == '7') {
            var elDown = (row + 1) * rowSize + col;
            var elLeft = row * rowSize + col - 1;

            if (isOccupiedCell(board, row + 1, col)) {
                union(parent, elDown, el);
            }
            if (isOccupiedCell(board, row, col - 1)) {
                union(parent, elLeft, el);
            }
        } else if (connection == 'L') {
            var elUp = (row - 1) * rowSize + col;
            var elRight = row * rowSize + col + 1;

            if (isOccupiedCell(board, row - 1, col)) {
                union(parent, elUp, el);
            }
            if (isOccupiedCell(board, row, col + 1)) {
                union(parent, elRight, el);
            }
        } else if (connection == 'J') {
            var elUp = (row - 1) * rowSize + col;
            var elLeft = row * rowSize + col - 1;

            if (isOccupiedCell(board, row - 1, col)) {
                union(parent, elUp, el);
            }
            if (isOccupiedCell(board, row, col - 1)) {
                union(parent, elLeft, el);
            }
        }
    }

    private static boolean isOccupiedCell(char[][] board, int row, int col) {
        char cell = valueAt(board, row, col);
        return cell != '.' && cell != '#';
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
