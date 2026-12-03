package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.utility.Matrix;

import java.awt.Point;
import java.util.HashSet;
import java.util.Set;

public class Day3 extends InputParser {
    private static final String REGEX_1 = "(.)";
    private static final String REGEX_2 = null;

    public Day3() {
        super(2026, 3, REGEX_1, REGEX_2);
    }

    public Day3(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        Matrix matrix = new Matrix(configGroup, Matrix.DataType.CHARACTER);

        int width = matrix.getWidth();
        int height = matrix.getHeight();
        Set<Point> points = new HashSet<>(matrix.getCharacterLocations('#'));

        Long count = 0L;
        for (Point point : points) {
            int x = (int) point.getX();
            int y = (int) point.getY();
            for (int x1 = x + 1; x1 < width; x1++) {
                if (points.contains(new Point(x1, y))
                        && points.contains(new Point(x, y + x1 - x))
                        && points.contains(new Point(x1, y + x1 - x))) {
                    ++count;
                }
            }
        }

        return count;
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
