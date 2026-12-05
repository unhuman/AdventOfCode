package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day5Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "[9] [*9] [/2] [1->9] [oct] [bksp]\n" +
            "\n";

    static InputParser getDay(String data) {
        return new Day5(data);
    }

    @Test
    public void test1() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(4268L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test2() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(35332647L, day.processInput2(groups[0], groups[1]));
        }
    }
}
