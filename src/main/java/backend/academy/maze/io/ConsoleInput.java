package backend.academy.maze.io;

import java.io.InputStream;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(InputStream inputStream) {
        scanner = new Scanner(inputStream);
    }

    public int scanInt(int min, int max) throws InputMismatchException {
        int number;
        if (scanner.hasNextInt()) {
            number = scanner.nextInt();
        } else {
            throw new InputMismatchException("Not an integer");
        }
        if (min <= number && number <= max) {
            return number;
        }
        throw new InputMismatchException("Option number out of range");
    }

    public int[] scanTwoIntegers(int min1, int max1, int min2, int max2) throws InputMismatchException {
        int number1 = scanInt(min1, max1);
        int number2 = scanInt(min2, max2);

        return new int[]{number1, number2};
    }

    public int[] scanMazeDimensions(int min, int max) throws InputMismatchException {
        return scanTwoIntegers(min, max, min, max);
    }

    public int[] scanCoordinates(int maxRow, int maxCol) throws InputMismatchException {
        return scanTwoIntegers(0, maxCol, 0, maxRow);
    }
}

