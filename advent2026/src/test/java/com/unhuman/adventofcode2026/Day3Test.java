package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day3Test {
    // data must be at least 2 lines - add \n for single line data
    private static final String DATA = "" +
            "\n";

    static InputParser getDay(String data) {
        return new Day3(data);
    }

    @Test
    public void test1() {
        {
            String data = "#...#\n" +
                    ".....\n" +
                    ".....\n" +
                    ".....\n" +
                    "#...#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "#.###\n" +
                    ".##.#\n" +
                    "##.##\n" +
                    ".#.#.\n" +
                    ".##.#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "#..#\n" +
                    ".##.\n" +
                    ".##.\n" +
                    "#..#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(2L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "#...#..\n" +
                    ".......\n" +
                    "..#...#\n" +
                    ".......\n" +
                    "#...#..\n" +
                    ".......\n" +
                    "..#...#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(2L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "#.#.#\n" +
                    ".....\n" +
                    "#.#.#\n" +
                    ".....\n" +
                    "#.#.#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(5L, day.processInput1(groups[0], groups[1]));
        }
        {
            String data = "#####\n" +
                    "#####\n" +
                    "#####\n" +
                    "#####\n" +
                    "#####\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(30L, day.processInput1(groups[0], groups[1]));
        }


    }

    @Test
    public void test2() {
        {
            String data = "#...#\n" +
                    ".....\n" +
                    ".....\n" +
                    ".....\n" +
                    "#...#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = ".#...\n" +
                    "....#\n" +
                    ".....\n" +
                    "#....\n" +
                    "...#.\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "..#..\n" +
                    ".....\n" +
                    "#...#\n" +
                    ".....\n" +
                    "..#..\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "....#..\n" +
                    ".......\n" +
                    "#......\n" +
                    ".......\n" +
                    "......#\n" +
                    ".......\n" +
                    "..#....\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(1L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "#..#..#\n" +
                    ".......\n" +
                    ".......\n" +
                    "#..#..#\n" +
                    ".......\n" +
                    ".......\n" +
                    "#..#..#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(6L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "..#....\n" +
                    "....#..\n" +
                    ".#....#\n" +
                    "...#...\n" +
                    "#....#.\n" +
                    "..#....\n" +
                    "....#..\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(6L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "#.###\n" +
                    ".##.#\n" +
                    "##.##\n" +
                    ".#.#.\n" +
                    ".##.#\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(5L, day.processInput2(groups[0], groups[1]));
        }
        {
            String data = "#######\n" +
                    "#######\n" +
                    "#######\n" +
                    "#######\n" +
                    "#######\n" +
                    "#######\n" +
                    "#######\n";
            InputParser day = getDay(data);
            ConfigGroup[] groups = day.parseFiles();
            Assertions.assertEquals(196L, day.processInput2(groups[0], groups[1]));
        }
    }
}
