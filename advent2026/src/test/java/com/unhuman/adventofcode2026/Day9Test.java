package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day9Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "...#..\n" +
            "......\n" +
            "F...F.\n" +
            "L..7..\n" +
            "......\n" +
            "...#..\n" +
            "\n";

    static InputParser getDay(String data) {
        return new Day9(data);
    }

    @Test
    public void test1a() {
        {
            String data = DATA;
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(290521L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test1b() {
        {
            String data = "F-7\n" +
                    "|#|\n" +
                    "L-J\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(50104L, day.processInput1(groups[0], groups[1]));
        }
    }

    @Test
    public void test1c() {
        {
            String data = "..........\n" +
                    ".|.F..|...\n" +
                    "..|....-..\n" +
                    "...L.F-..J\n" +
                    "L...#...-.\n" +
                    ".....-...|\n" +
                    "..7#L..|..\n" +
                    "|.........\n" +
                    "..||..-.-.\n" +
                    "..........\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1853455L, day.processInput1(groups[0], groups[1]));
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
