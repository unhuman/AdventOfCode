package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;

import java.util.HashSet;
import java.util.Set;

public class Day8 extends InputParser {
    private static final String REGEX_1 = "(.*):\\s+(.*)";
    private static final String REGEX_2 = null;

    public Day8() {
        super(2026, 8, REGEX_1, REGEX_2);
    }

    public Day8(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        String seed = "";
        int start = 0;
        int length = 0;
        for (ItemLine line : group0) {
            switch (line.getString(0)) {
                case "Seed":
                    seed = line.getString(1);
                    break;
                case "Password start":
                    start = line.getInt(1);
                    break;
                case "Password length":
                    length = line.getInt(1);
                    break;
            }
        }

        int begin = 0;
        int extent = 1;
        StringBuilder passwordCreator = new StringBuilder(seed);

        while (passwordCreator.length() < start + length) {
            StringBuilder flipper = new StringBuilder(passwordCreator.substring(begin, begin + extent)).reverse();
            ++begin;
            ++extent;
            passwordCreator.append(flipper);
        }

        return passwordCreator.substring(start - 1, start + length - 1);
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {

        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        String seed = "";
        long start = 0;
        int length = 0;
        for (ItemLine line : group0) {
            switch (line.getString(0)) {
                case "Seed":
                    seed = line.getString(1);
                    break;
                case "Password start":
                    start = line.getLong(1) + 100000000000000L;
                    break;
                case "Password length":
                    length = line.getInt(1);
                    break;
            }
        }

        int begin = 0;
        int extent = 1;
        StringBuilder passwordCreator = new StringBuilder(seed);

        Set<String> candidates = new HashSet<>();
        while (passwordCreator.length() < start + length) {
            StringBuilder flipper = new StringBuilder(passwordCreator.substring(begin, begin + extent)).reverse();
            ++begin;
            ++extent;
            passwordCreator.append(flipper);
            int skips = 0;
            if (passwordCreator.length() > length) {
                int passwordPoint = passwordCreator.length() - length;
                String candidate = passwordCreator.substring(passwordPoint, passwordPoint + length);
                if (!candidates.contains(candidate)) {
                    candidates.add(candidate);
                    System.out.println("Candidate: " + candidates.size() + " " + candidate + " skips " + skips);
                    skips = 0;
                } else {
                    System.out.println("SKIP");
                    ++skips;
//                    break;
                }
            }
        }




        //return passwordCreator.substring(start - 1, start + length - 1);
        return 2L;
    }
}
