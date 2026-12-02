package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;

import java.util.HashMap;
import java.util.Map;

public class Day2 extends InputParser {
    private static final String REGEX_1 = "(.)";
    private static final String REGEX_2 = null;

    private static final String RAINBOW = "roygbv";
    private static final String RAINBO_DISTANCERW = RAINBOW + RAINBOW;


    public Day2() {
        super(2026, 2, REGEX_1, REGEX_2);
    }

    public Day2(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        final Map<Character, Map<Character, Integer>> rainbow = new HashMap<>();

        for (char c: RAINBOW.toCharArray()) {
            int from = RAINBO_DISTANCERW.indexOf(c);
            rainbow.put(c, new HashMap<>());

            for (char c2: RAINBOW.toCharArray()) {
                int to = RAINBO_DISTANCERW.indexOf(from, c2);
                rainbow.get(c).put(c2, to - from);
            }
        }


        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Long distance = 0L;
        Character fromChar = 'r';
        ItemLine line = group0.getFirst();
        for (int itemNum = 0; itemNum < line.size(); itemNum++) {
            Character toChar = line.getChar(itemNum);
        }

        // Here's code for a 2nd group, if needed
//        GroupItem group1 = configGroup1.getFirst;
//        for (ItemLine line : group1) {
//            for (int itemNum = 0; itemNum < line.size(); itemNum++) {
////                char value = line.getChar(itemNum);
////                String value = line.getString(itemNum);
////                Long value = line.getLong(itemNum);
//            }
//        }


        return 1;
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
