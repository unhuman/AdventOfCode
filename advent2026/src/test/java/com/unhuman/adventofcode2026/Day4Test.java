package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day4Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "rgbrgbrgbr\n" +
            "?rv\n" +
            "o??v???y\n" +
            "??bg?v??\n" +
            "??b?????\n" +
            "???\n" +
            "\n";

    static InputParser getDay(String data) {
        return new Day4(data);
    }

    @Test
    public void test1() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(16L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test2() {
        {
            String data = "rro??\n" +
                    "?g\n" +
                    "?g???\n" +
                    "??r?????\n" +
                    "??g?\n" +
                    "??\n" +
                    "yy?v?o\n" +
                    "???v\n" +
                    "b?g??\n" +
                    "?y??v?or\n" +
                    "????r?o\n" +
                    "??\n" +
                    "?????\n" +
                    "?r??v?r\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(16L, day.processInput2(groups[0], groups[1]));
        }
    }
}
