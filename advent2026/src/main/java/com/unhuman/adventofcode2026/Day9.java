package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.utility.Matrix;

import java.util.Objects;

public class Day9 extends InputParser {
    //private static final String REGEX_1 = "(#\\.7FLJ\\-\\|)";
    private static final String REGEX_1 = "(.)";
    private static final String REGEX_2 = null;

    enum CanConnect { NO, MAYBE, YES }

    public Day9() {
        super(2026, 9, REGEX_1, REGEX_2);
    }

    public Day9(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    public CanConnect canGoLeft(Matrix matrix, int x, int y) {
        Character left = matrix.getValue(x - 1, y);
        if (left == null) {
            return CanConnect.NO;
        }
        if (left == '.') {
            return CanConnect.MAYBE;
        }
        return (Objects.equals(left, 'F')
                || Objects.equals(left, 'L')
                || Objects.equals(left, '-')) ? CanConnect.YES : CanConnect.NO;
    }

    public CanConnect canGoRight(Matrix matrix, int x, int y) {
        Character right = matrix.getValue(x + 1, y);
        if (right == null) {
            return CanConnect.NO;
        }
        if (right == '.') {
            return CanConnect.MAYBE;
        }
        return (Objects.equals(right, '7')
                || Objects.equals(right, 'J')
                || Objects.equals(right, '-')) ? CanConnect.YES : CanConnect.NO;
    }

    public CanConnect canGoUp(Matrix matrix, int x, int y) {
        Character up = matrix.getValue(x, y - 1);
        if (up == null) {
            return CanConnect.NO;
        }
        if (up == '.') {
            return CanConnect.MAYBE;
        }
        return (Objects.equals(up, '|')
                || Objects.equals(up, '7')
                || Objects.equals(up, 'F')) ? CanConnect.YES : CanConnect.NO;
    }

    public CanConnect canGoDown(Matrix matrix, int x, int y) {
        Character down = matrix.getValue(x, y + 1);
        if (down == null) {
            return CanConnect.NO;
        }
        if (down == '.') {
            return CanConnect.MAYBE;
        }
        return (Objects.equals(down, '|')
                || Objects.equals(down, 'J')
                || Objects.equals(down, 'L')) ? CanConnect.YES : CanConnect.NO;
    }

    public Character determineCharacter(Matrix matrix, int x, int y) {
        int canConnects = 0;
        int mightConnects = 0;
        CanConnect canGoLeft = canGoLeft(matrix, x, y);
        canConnects += (canGoLeft == CanConnect.YES) ? 1 : 0;
        mightConnects += (canGoLeft == CanConnect.MAYBE) ? 1 : 0;

        CanConnect canGoRight = canGoRight(matrix, x, y);
        canConnects += (canGoRight == CanConnect.YES) ? 1 : 0;
        mightConnects += (canGoRight == CanConnect.MAYBE) ? 1 : 0;

        CanConnect canGoUp = canGoUp(matrix, x, y);
        canConnects += (canGoUp == CanConnect.YES) ? 1 : 0;
        mightConnects += (canGoUp == CanConnect.MAYBE) ? 1 : 0;

        CanConnect canGoDown = canGoDown(matrix, x, y);
        canConnects += (canGoDown == CanConnect.YES) ? 1 : 0;
        mightConnects += (canGoDown == CanConnect.MAYBE) ? 1 : 0;

        // If we have 2 options to connect, that's legit.
        if (canConnects == 2) {
            // Convert Maybes to No
            canGoLeft = (canGoLeft == CanConnect.MAYBE) ? CanConnect.NO : canGoLeft;
            canGoRight = (canGoRight == CanConnect.MAYBE) ? CanConnect.NO : canGoRight;
            canGoUp = (canGoUp == CanConnect.MAYBE) ? CanConnect.NO : canGoUp;
            canGoDown = (canGoDown == CanConnect.MAYBE) ? CanConnect.NO : canGoDown;
        } else if (canConnects + mightConnects == 2) {
            // Update Maybes to Yes
            canGoLeft = (canGoLeft == CanConnect.MAYBE) ? CanConnect.YES : canGoLeft;
            canGoRight = (canGoRight == CanConnect.MAYBE) ? CanConnect.YES : canGoRight;
            canGoUp = (canGoUp == CanConnect.MAYBE) ? CanConnect.YES : canGoUp;
            canGoDown = (canGoDown == CanConnect.MAYBE) ? CanConnect.YES : canGoDown;
        } else {
            return null;
        }

        // -
        if (canGoLeft == CanConnect.YES && canGoRight == CanConnect.YES
                && canGoUp != CanConnect.YES && canGoDown != CanConnect.YES) {
            return '-';
        }
        // |
        if (canGoLeft != CanConnect.YES && canGoRight != CanConnect.YES
                && canGoUp == CanConnect.YES && canGoDown == CanConnect.YES) {
            return '|';
        }
        // 7
        if (canGoLeft == CanConnect.YES && canGoRight != CanConnect.YES
                && canGoUp != CanConnect.YES && canGoDown == CanConnect.YES) {
            return '7';
        }
        // F
        if (canGoLeft != CanConnect.YES && canGoRight == CanConnect.YES
                && canGoUp != CanConnect.YES && canGoDown == CanConnect.YES) {
            return 'F';
        }
        // L
        if (canGoLeft != CanConnect.YES && canGoRight == CanConnect.YES
                && canGoUp == CanConnect.YES && canGoDown != CanConnect.YES) {
            return 'L';
        }
        // J
        if (canGoLeft == CanConnect.YES && canGoRight != CanConnect.YES
                && canGoUp == CanConnect.YES && canGoDown != CanConnect.YES) {
            return 'J';
        }
        return null;
    }

    public long calcScore(Matrix matrix) {
        long score = 0;

        for (int y = 0; y < matrix.getHeight(); ++y) {
            for (int x = 0; x < matrix.getWidth(); ++x) {
                long value = 0;
                switch (matrix.getValue(x, y)) {
                    case '|':
                        value = 2L;
                        break;
                    case '-':
                        value = 3L;
                        break;
                    case 'F':
                        value = 5L;
                        break;
                    case '7':
                        value = 7L;
                        break;
                    case 'L':
                        value = 11L;
                        break;
                    case 'J':
                        value = 13L;
                        break;
                }
                score += value * (1 + (x * 1000) + y);
            }
        }

        return score;
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Matrix matrix = new Matrix(group0, Matrix.DataType.CHARACTER);

        boolean found;
        do {
            found = false;
            for (int y = 0; y < matrix.getHeight(); ++y) {
                for (int x = 0; x < matrix.getWidth(); ++x) {
                    if (matrix.getValue(x, y) == '.') {
                        Character fixChar = determineCharacter(matrix, x, y);
                        if (fixChar != null) {
                            matrix.setValue(x, y, fixChar);
                            found = true;
                        }
                    }
                }
            }
        } while (found);

        System.out.println(matrix);

        return calcScore(matrix);
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
