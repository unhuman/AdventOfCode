package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day11Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA =
            "acc = acc + 48 if acc < 460\n" +
            "acc = 1538 - acc\n" +
            "acc = 2109 - acc if acc > 1055\n" +
            "acc = acc + 513\n" +
            "acc = acc + -8 if acc > 1554\n" +
            "acc = 3937 - acc\n" +
            "acc = 4773 - acc if acc > 2385\n" +
            "acc = acc + 1 if acc > 2380\n" +
            "acc = 4765 - acc if acc < 2382\n" +
            "acc = acc + -1 if acc < 2384\n" +
            "acc = 4769 - acc if acc < 2385\n" +
            "acc = acc + -359\n\n";

    static InputParser getDay(String data) {
        return new Day11(data);
    }

    @Test
    public void test1() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(3545L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test2() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(40L, day.processInput2(groups[0], groups[1]));
        }
    }
}
