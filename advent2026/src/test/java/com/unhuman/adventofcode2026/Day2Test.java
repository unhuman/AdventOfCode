package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day2Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "obbvb" +
            "\n";

    static InputParser getDay(String data) {
        return new Day2(data);
    }

    @Test
    public void test1() {
        {
            String data = "obbvb\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(16L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "roygbv\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(11L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "vbgyor\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(30L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "vvvvvv\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(35L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test2() {
        {
            String data = "rybryb\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(32L, day.processInput2(groups[0], groups[1]));
        }        {
            String data = "vrvbvg\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(33L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "groovyyoyo\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(55L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "roygbvroygbvroygbv\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(103L, day.processInput2(groups[0], groups[1]));
        }
    }
}
