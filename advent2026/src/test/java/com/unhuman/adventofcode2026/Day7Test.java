package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day7Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "A is at 10606,13707\n" +
            "B is +17,-161 from A\n" +
            "C is -91,+60 from D\n" +
            "E is at 10379,13888\n" +
            "G is +0,-0 from H\n" +
            "SHOVEL is between F and C\n" +
            "F is at 9960,13817\n" +
            "D is between E and B" +
            "\n";

    static InputParser getDay(String data) {
        return new Day7(data);
    }

    @Test
    public void test1() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals("10185,13797", day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test2() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(0L, day.processInput2(groups[0], groups[1]));
        }
    }
}
