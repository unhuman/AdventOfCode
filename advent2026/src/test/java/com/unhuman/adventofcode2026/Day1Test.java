package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day1Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "57\n" +
            "57\n" +
            "55\n" +
            "57\n" +
            "76\n" +
            "78\n" +
            "57\n" +
            "45\n" +
            "43\n" +
            "78\n" +
            "43\n" +
            "76\n" +
            "43\n" +
            "78\n" +
            "57\n" +
            "45\n" +
            "57\n" +
            "76\n" +
            "43\n" +
            "43\n" +
            "76" +
            "\n";

    static InputParser getDay(String data) {
        return new Day1(data);
    }

    @Test
    public void test1() {
        String data = DATA;
        InputParser day = getDay(data);
        ConfigGroup[] groups = day.parseFiles();
        Assertions.assertEquals(186276L, day.processInput1(groups[0], groups[1]));
    }

    @Test
    public void test2() {
        String data = DATA;
        InputParser day = getDay(data);
        ConfigGroup[] groups = day.parseFiles();
        Assertions.assertEquals(193050L, day.processInput2(groups[0], groups[1]));
    }
}
