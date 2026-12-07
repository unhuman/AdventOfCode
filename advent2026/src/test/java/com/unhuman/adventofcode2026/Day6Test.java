package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day6Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "7-8\n" +
            "6-9,8\n" +
            "1-4,6\n" +
            "5-7,6,2\n" +
            "9-2,4\n" +
            "3-1\n" +
            "8-3\n" +
            "\n";

    static InputParser getDay(String data) {
        return new Day6(data);
    }

    @Test
    public void test1() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(6L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test2() {
        {
            String data = DATA;
            InputParser day = getDay(data);

//            SparseMatrix<Long> matrix = new SparseMatrix<>();
//            matrix.put(new Point(11, 20), 1L);
//            matrix.put(new Point(10, 22), 2L);
//            matrix.put(new Point(12, 20), 3L);
//            ((Day6) day).setMatrix(matrix);

            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(0L, day.processInput2(groups[0], groups[1]));
        }
    }
}
